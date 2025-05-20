package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.annotation.Facade;
import com.kayple.healthmonitor.constant.HealthStatus;
import com.kayple.healthmonitor.dto.ProjectHealthLogDto;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectHealthLog;
import com.kayple.healthmonitor.mapper.ProjectHealthLogMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;

@Facade
@RequiredArgsConstructor
public class ProjectHealthLogFacade {

    private final ProjectHealthLogService projectHealthLogService;
    private final ProjectService projectService;
    private final ProjectHealthLogMapper projectHealthLogMapper;

    public ProjectHealthLogDto.Response performHealthCheck(String domainName) {
        Project project = projectService.getNullableProjectByDomainName(domainName);
        String healthUrl = domainName + "/actuator/health";
        HealthStatus status;
        int responseTimeMs;

        try {
            long start = System.currentTimeMillis();
            ResponseEntity<String> response = new RestTemplate().getForEntity(healthUrl, String.class);
            long end = System.currentTimeMillis();
            responseTimeMs = (int) (end - start);
            if(response.getStatusCode().is2xxSuccessful() && Objects.requireNonNull(response.getBody()).contains("\"status\":\"UP\"")) {
                status = HealthStatus.UP;
            } else {
                status = HealthStatus.DOWN;
            }
        } catch (Exception e) {
            status = HealthStatus.OUT_OF_SERVICE;
            responseTimeMs = -1;
        }
        return projectHealthLogMapper.toResponse(projectHealthLogService.save(project, status, responseTimeMs));
    }
}
