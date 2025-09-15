package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.constant.HealthStatus;
import com.kayple.healthmonitor.dto.ProjectStatusDto;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectHealthLog;
import com.kayple.healthmonitor.mapper.ProjectHealthLogMapper;
import com.kayple.healthmonitor.repository.projectHealthLog.ProjectHealthLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectHealthLogService {

    private final ProjectHealthLogRepository projectHealthLogRepository;
    private final ProjectHealthLogMapper projectHealthLogMapper;

    @Transactional
    public ProjectHealthLog save(Project project, HealthStatus status, int responseTimeMs) {
        ProjectHealthLog projectHealthLog = new ProjectHealthLog(project, status, responseTimeMs);
        return projectHealthLogRepository.save(projectHealthLog);
    }

    @Transactional(readOnly = true)
    public Page<ProjectHealthLog> search(Pageable pageable) {
        return projectHealthLogRepository.search(pageable);
    }


    @Transactional(readOnly = true)
    public List<ProjectHealthLog> getLastNLogs(String projectCode, int n) {
        return projectHealthLogRepository.findTopNByProjectIdOrderByCreatedAtDesc(projectCode, n);
    }

    @Transactional
    public void deleteLogsOlderThanDays(int days) {
        LocalDateTime cutOffDate = LocalDateTime.now().minusDays(days);
        projectHealthLogRepository.deleteAllByCreatedAtBefore(cutOffDate);
    }

    @Transactional(readOnly = true)
    public List<ProjectStatusDto> getAllProjectsStatus() {
        List<ProjectHealthLog> latestHealthLogs = projectHealthLogRepository.findAllLatestHealthLogs();

        return latestHealthLogs.stream()
                .map(projectHealthLogMapper::toProjectStatusDto)
                .collect(Collectors.toList());
    }



}
