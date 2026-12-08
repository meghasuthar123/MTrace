
package com.mtrace.mtrace_backend.repository;

import com.mtrace.mtrace_backend.entity.MonitoringEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MonitoringEventRepository
        extends JpaRepository<MonitoringEvent, Long> {

    List<MonitoringEvent> findBySessionId(Long sessionId);
}
