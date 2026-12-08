
package com.mtrace.mtrace_backend.repository;

import com.mtrace.mtrace_backend.entity.MonitoringSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MonitoringSessionRepository
        extends JpaRepository<MonitoringSession, Long> {

    List<MonitoringSession> findByApplicationId(Long applicationId);
}
