
package com.mtrace.mtrace_backend.controller;

import com.mtrace.mtrace_backend.dto.MonitoringEventRequest;
import com.mtrace.mtrace_backend.service.MonitoringService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/monitoring")
public class MonitoringController {

    private final MonitoringService monitoringService;

    public MonitoringController(MonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @GetMapping("/hello")
    public String testMonitoring() {
        return "MTrace Backend is Working!";
    }

    @PostMapping("/events")
    public String receiveEvent(@RequestBody MonitoringEventRequest event) {

        monitoringService.processEvent(event);

        return "Monitoring Event Received Successfully!";
    }
}
