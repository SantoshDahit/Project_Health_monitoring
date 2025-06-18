package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.annotation.Facade;
import com.kayple.healthmonitor.constant.HealthStatus;
import com.kayple.healthmonitor.dto.ProjectDto;
import com.kayple.healthmonitor.dto.ProjectStatusDto;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.mapper.ProjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Facade
@RequiredArgsConstructor
public class ProjectFacade {

    private final ProjectService projectService;
    private final ProjectMapper projectMapper;

    @Transactional
    public ProjectDto.Response save (ProjectDto.PostRequest postRequest) {
        Project project = projectService.save(postRequest.name(), postRequest.domainName(), postRequest.isMonitoring());
        return projectMapper.toResponse(project);
    }

    @Transactional(readOnly = true)
    public Page<ProjectDto.Response> search (Pageable pageable) {
        return projectService.search(pageable).map(projectMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<ProjectStatusDto> getAllProjectsStatus() {
        List<Project> projects = projectService.getAllProjects();
        List<ProjectStatusDto> results = new ArrayList<>();

        for (Project project : projects) {
            String projectCode = project.getCode();
            ProjectStatusDto projectStatusDto = getProjectStatusByCode(projectCode);
            results.add(projectStatusDto);
        }

        return results;
    }

    public ProjectStatusDto getProjectStatusByCode (String projectCode) {
        Project project = projectService.getByCode(projectCode);

        String domainName = project.getDomainName();
        String healthUrl = domainName + "/actuator/health/liveness";

        HealthStatus status;
        int responseTimeMs;

        try {
            long start = System.currentTimeMillis();
            ResponseEntity<String> response = new RestTemplate().getForEntity(healthUrl, String.class);
            long end = System.currentTimeMillis();
            responseTimeMs = (int) (end - start);

            if (response.getStatusCode().is2xxSuccessful()
                    && Objects.requireNonNull(response.getBody()).contains("\"status\":\"UP\"")) {
                status = HealthStatus.UP;
            } else {
                status = HealthStatus.DOWN;
            }
        } catch (Exception e) {
            status = HealthStatus.DOWN;
            responseTimeMs = -1;
        }

        ProjectDto.Response projectDto = projectMapper.toResponse(project);
        return new ProjectStatusDto(projectDto, status, responseTimeMs, LocalDateTime.now());
    }

    @Transactional
    public ProjectDto.Response update (String code, ProjectDto.PatchRequest patchRequest) {
        Project project = projectService.updateMonitoring(code, patchRequest.isMonitoring());
        return projectMapper.toResponse(project);
    }
    //next update
}
