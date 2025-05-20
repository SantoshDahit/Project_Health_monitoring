package com.kayple.healthmonitor.repository.projectHealthLog.project;

import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectHealthLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProjectHealthLogRepository {

    ProjectHealthLog save (ProjectHealthLog projectHealthLog);
    Page<ProjectHealthLog> search(Pageable pageable);
    Optional<ProjectHealthLog> findByCode(String code);
}
