package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.annotation.Facade;
import com.kayple.healthmonitor.dto.ProjectManagerDto;
import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectManager;
import com.kayple.healthmonitor.mapper.ProjectManagerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

@Facade
@RequiredArgsConstructor
public class ProjectManagerFacade {

    private final ProjectManagerService projectManagerService;
    private final ManagerService managerService;
    private final ProjectService projectService;
    private final ProjectManagerMapper projectManagerMapper;

    @Transactional
    public ProjectManagerDto.Response save (ProjectManagerDto.PostRequest postRequest){
        Manager manager = managerService.getByCode(postRequest.managerCode());
        Project project = projectService.getByCode(postRequest.projectCode());
        ProjectManager projectManager = projectManagerService.save(manager, project);
        return projectManagerMapper.toResponse(projectManager);
    }

    @Transactional(readOnly = true)
    public Page<ProjectManagerDto.Response> search (Pageable pageable) {
        return projectManagerService.search(pageable).map(projectManagerMapper::toResponse);
    }
}
