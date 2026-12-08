
package com.mtrace.mtrace_backend.service;

import com.mtrace.mtrace_backend.dto.MonitoringEventRequest;
import org.springframework.stereotype.Service;

@Service
public class MonitoringService {

    public void processEvent(MonitoringEventRequest event) {

        System.out.println("Processing Monitoring Event...");

        System.out.println("Method: " + event.getMethodName());
        System.out.println("Execution Time: " + event.getExecutionTime() + " ms");

        if (event.isSlow()) {
            System.out.println("WARNING: Slow Method Detected!");
        }

        if (event.getException() != null) {
            System.out.println("Exception Detected: " + event.getException());
        }
    }
}
