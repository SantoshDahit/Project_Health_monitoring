package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.annotation.Facade;
import com.kayple.healthmonitor.dto.ProjectDto;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.mapper.ProjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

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
}
