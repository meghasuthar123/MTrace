
package com.mtrace.mtrace_backend.service;

import com.mtrace.mtrace_backend.dto.MonitoringEventRequest;
import com.mtrace.mtrace_backend.entity.MonitoringEvent;
import com.mtrace.mtrace_backend.entity.MonitoringSession;
import com.mtrace.mtrace_backend.repository.MonitoringEventRepository;
import com.mtrace.mtrace_backend.repository.MonitoringSessionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class MonitoringEventService {

    private final MonitoringEventRepository eventRepository;
    private final MonitoringSessionRepository sessionRepository;

    public MonitoringEventService(
            MonitoringEventRepository eventRepository,
            MonitoringSessionRepository sessionRepository) {
        this.eventRepository = eventRepository;
        this.sessionRepository = sessionRepository;
    }


    @Transactional
    public MonitoringEvent saveEvent(
            Long sessionId,
            String email,
            MonitoringEventRequest request) {

        MonitoringSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() ->
                        new RuntimeException("Monitoring session not found!"));

        if (!session.getApplication().getUser().getEmail().equals(email)) {
            throw new RuntimeException("You are not authorized!");
        }

        MonitoringEvent event = new MonitoringEvent();

        event.setSession(session);
        event.setMethodName(request.getMethodName());
        event.setExecutionTime(request.getExecutionTime());
        event.setInvocationCount(request.getInvocationCount());
        event.setSlow(request.isSlow());
        event.setException(request.getException());
        event.setRecordedAt(LocalDateTime.now());

        return eventRepository.save(event);
    }

}
