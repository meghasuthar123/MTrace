
package com.mtrace.mtrace_backend.service;

import org.springframework.stereotype.Service;

@Service
public class JarExecutionService {

    public void startApplication(
            Long sessionId,
            String jarFilePath,
            String token
    ) {

        System.out.println("Preparing MTrace process...");
        System.out.println("Session ID: " + sessionId);
        System.out.println("JAR Path: " + jarFilePath);

        // ProcessBuilder integration will be added next.
    }
}
