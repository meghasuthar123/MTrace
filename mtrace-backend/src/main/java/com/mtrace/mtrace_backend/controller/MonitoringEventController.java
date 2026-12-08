
package com.mtrace.mtrace_backend.controller;

import com.mtrace.mtrace_backend.dto.MonitoringEventRequest;
import com.mtrace.mtrace_backend.service.MonitoringEventService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/monitoring/sessions")
public class MonitoringEventController {

    private final MonitoringEventService eventService;

    public MonitoringEventController(
            MonitoringEventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/{sessionId}/events")
    public String receiveEvent(
            @PathVariable Long sessionId,
            @RequestBody MonitoringEventRequest request,
            Authentication authentication) {

        eventService.saveEvent(
                sessionId,
                authentication.getName(),
                request
        );

        return "Monitoring event saved successfully!";
    }
}
