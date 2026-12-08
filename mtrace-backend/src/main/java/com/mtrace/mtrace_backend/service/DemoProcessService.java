
package com.mtrace.mtrace_backend.service;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class DemoProcessService {

    private final Map<Long, Process> runningProcesses =
            new ConcurrentHashMap<>();

    private static final String JAVA =
            "C:\\Program Files\\Eclipse Adoptium\\jdk-17.0.21.10002-hotspot\\bin\\java.exe";

    private static final String AGENT =
            "C:\\Users\\dimpl\\OneDrive\\Documents\\MTrace\\mtrace-agent\\target\\mtrace-agent-1.0-SNAPSHOT-shaded.jar";

    private static final String DEMO_APP =
            "C:\\Users\\dimpl\\OneDrive\\Documents\\MTrace\\demo-app\\target\\demo-app-1.0-SNAPSHOT.jar";

    public synchronized void startDemo(
            Long sessionId, String token) throws Exception {

        if (runningProcesses.containsKey(sessionId)
                && runningProcesses.get(sessionId).isAlive()) {
            throw new IllegalStateException(
                    "Demo application is already running for this session.");
        }

        ProcessBuilder builder = new ProcessBuilder(
                JAVA,
                "-javaagent:" + AGENT,
                "-Dmtrace.sessionId=" + sessionId,
                "-Dmtrace.token=" + token,
                "-Dmtrace.backendUrl=http://localhost:8080",
                "-cp", DEMO_APP,
                "com.mtrace.demo.DemoApplication"
        );

        builder.redirectErrorStream(true);

        Process process = builder.start();
        runningProcesses.put(sessionId, process);

        Thread outputReader = new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println("[MTRACE DEMO] " + line);
                }
            } catch (Exception e) {
                System.err.println("Could not read demo output: "
                        + e.getMessage());
            }
        });

        outputReader.setDaemon(true);
        outputReader.start();

        process.onExit().thenRun(() ->
                runningProcesses.remove(sessionId, process));
    }

    public synchronized void stopDemo(Long sessionId) {
        Process process = runningProcesses.remove(sessionId);

        if (process != null && process.isAlive()) {
            process.destroy();

            if (process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }

    public boolean isRunning(Long sessionId) {
        Process process = runningProcesses.get(sessionId);
        return process != null && process.isAlive();
    }
}
