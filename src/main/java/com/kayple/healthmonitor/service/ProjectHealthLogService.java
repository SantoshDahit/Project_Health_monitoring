package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.constant.HealthStatus;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectHealthLog;
import com.kayple.healthmonitor.mapper.ProjectHealthLogMapper;
import com.kayple.healthmonitor.repository.projectHealthLog.project.ProjectHealthLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectHealthLogService {

    private final ProjectHealthLogRepository projectHealthLogRepository;
    private final ProjectHealthLogMapper projectHealthLogMapper;

    public ProjectHealthLog save (Project project, HealthStatus status, int responseTimeMs){
        ProjectHealthLog projectHealthLog = new ProjectHealthLog(project, status, responseTimeMs);
        return projectHealthLogRepository.save(projectHealthLog);
    }

    public Page<ProjectHealthLog> search (Pageable pageable) {
        return projectHealthLogRepository.search(pageable);
    }


}
