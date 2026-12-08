
package com.mtrace.mtrace_backend.controller;

import com.mtrace.mtrace_backend.entity.MonitoringSession;
import com.mtrace.mtrace_backend.service.MonitoringSessionService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class MonitoringSessionController {

    private final MonitoringSessionService sessionService;

    public MonitoringSessionController(
            MonitoringSessionService sessionService) {

        this.sessionService = sessionService;
    }

    // START SESSION
    @PostMapping("/start/{applicationId}")
    public ResponseEntity<MonitoringSession> startSession(
            @PathVariable Long applicationId,
            Authentication authentication) {

        MonitoringSession session =
                sessionService.startSession(
                        applicationId,
                        authentication.getName()
                );

        return ResponseEntity.ok(session);
    }

    // COMPLETE SESSION
    @PostMapping("/complete/{sessionId}")
    public ResponseEntity<MonitoringSession> completeSession(
            @PathVariable Long sessionId,
            Authentication authentication) {

        MonitoringSession session =
                sessionService.completeSession(
                        sessionId,
                        authentication.getName()
                );

        return ResponseEntity.ok(session);
    }

    // GET APPLICATION SESSIONS
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<MonitoringSession>> getSessions(
            @PathVariable Long applicationId,
            Authentication authentication) {

        List<MonitoringSession> sessions =
                sessionService.getApplicationSessions(
                        applicationId,
                        authentication.getName()
                );

        return ResponseEntity.ok(sessions);
    }
}
