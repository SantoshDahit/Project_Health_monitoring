package com.kayple.healthmonitor.repository.projectHealthLog.project;

import com.kayple.healthmonitor.entity.ProjectHealthLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectHealthLogJpaRepository extends JpaRepository<ProjectHealthLog, String> {
    Optional<ProjectHealthLog> findByCode(String code);
}
