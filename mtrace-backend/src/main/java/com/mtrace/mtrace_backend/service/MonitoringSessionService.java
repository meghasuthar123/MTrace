
package com.mtrace.mtrace_backend.service;

import com.mtrace.mtrace_backend.entity.Application;
import com.mtrace.mtrace_backend.entity.MonitoringSession;
import com.mtrace.mtrace_backend.repository.ApplicationRepository;
import com.mtrace.mtrace_backend.repository.MonitoringSessionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MonitoringSessionService {

    private final MonitoringSessionRepository sessionRepository;
    private final ApplicationRepository applicationRepository;

    public MonitoringSessionService(
            MonitoringSessionRepository sessionRepository,
            ApplicationRepository applicationRepository) {

        this.sessionRepository = sessionRepository;
        this.applicationRepository = applicationRepository;
    }

    // START MONITORING SESSION
    @Transactional
    public MonitoringSession startSession(
            Long applicationId,
            String email) {

        Application application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found!")
                );

        if (!application.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied!");
        }

        MonitoringSession session = new MonitoringSession();

        session.setApplication(application);
        session.setStartedAt(LocalDateTime.now());
        session.setStatus("STARTING");

        return sessionRepository.save(session);
    }

    // COMPLETE MONITORING SESSION
    @Transactional
    public MonitoringSession completeSession(
            Long sessionId,
            String email) {

        MonitoringSession session = sessionRepository
                .findById(sessionId)
                .orElseThrow(() ->
                        new RuntimeException("Session not found!")
                );

        if (!session.getApplication().getUser()
                .getEmail().equals(email)) {
            throw new RuntimeException("Access denied!");
        }

        session.setEndedAt(LocalDateTime.now());
        session.setStatus("COMPLETED");

        return sessionRepository.save(session);
    }

    // GET APPLICATION MONITORING SESSIONS
    @Transactional(readOnly = true)
    public List<MonitoringSession> getApplicationSessions(
            Long applicationId,
            String email) {

        Application application = applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found!")
                );

        if (!application.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied!");
        }

        return sessionRepository.findByApplicationId(applicationId);
    }
}
