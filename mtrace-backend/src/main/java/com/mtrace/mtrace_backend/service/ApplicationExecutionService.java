
package com.mtrace.mtrace_backend.service;

import com.mtrace.mtrace_backend.entity.Application;
import com.mtrace.mtrace_backend.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ApplicationExecutionService {

    private final ApplicationRepository applicationRepository;

    private final Map<Long, Process> runningProcesses =
            new ConcurrentHashMap<>();

    private static final String JAVA =
            "C:\\Program Files\\Eclipse Adoptium\\jdk-17.0.21.10002-hotspot\\bin\\java.exe";

    private static final String AGENT =
            "C:\\Users\\dimpl\\OneDrive\\Documents\\MTrace\\mtrace-agent\\target\\mtrace-agent-1.0-SNAPSHOT-shaded.jar";

    public ApplicationExecutionService(
            ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public synchronized void startApplication(
            Long applicationId,
            Long sessionId,
            String email,
            String token) throws Exception {

        Application application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        if (!application.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied");
        }

        if (runningProcesses.containsKey(sessionId)
                && runningProcesses.get(sessionId).isAlive()) {
            throw new IllegalStateException(
                    "Application is already running");
        }

        Path jarPath = Path.of(application.getJarFilePath())
                .toAbsolutePath().normalize();

        if (!Files.isRegularFile(jarPath)
                || !Files.isReadable(jarPath)) {
            throw new IllegalArgumentException(
                    "Uploaded JAR file not found or unreadable");
        }

        Path agentPath = Path.of(AGENT);

        if (!Files.isRegularFile(agentPath)) {
            throw new IllegalStateException(
                    "MTrace Agent JAR not found");
        }

        ProcessBuilder builder = new ProcessBuilder(
                JAVA,
                "-javaagent:" + agentPath,
                "-Dmtrace.sessionId=" + sessionId,
                "-Dmtrace.token=" + token,
                "-Dmtrace.backendUrl=http://localhost:8080",
                "-jar",
                jarPath.toString()
        );

        builder.redirectErrorStream(true);

        Process process = builder.start();
        runningProcesses.put(sessionId, process);

        Thread outputReader = new Thread(() -> {
            try (var reader = process.inputReader()) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(
                            "[MTRACE APP " + sessionId + "] " + line);
                }
            } catch (Exception e) {
                System.err.println(
                        "Application output error: " + e.getMessage());
            }
        });

        outputReader.setDaemon(true);
        outputReader.start();

        process.onExit().thenRun(() -> {
            runningProcesses.remove(sessionId, process);
            System.out.println(
                    "MTrace application process ended: " + sessionId);
        });
    }

    public synchronized void stopApplication(Long sessionId) {
        Process process = runningProcesses.remove(sessionId);

        if (process != null && process.isAlive()) {
            process.destroy();
        }
    }

    public boolean isRunning(Long sessionId) {
        Process process = runningProcesses.get(sessionId);
        return process != null && process.isAlive();
    }
}
