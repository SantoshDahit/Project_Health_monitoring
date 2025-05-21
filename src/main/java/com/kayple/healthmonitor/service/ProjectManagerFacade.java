package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.annotation.Facade;
import com.kayple.healthmonitor.dto.ProjectManagerDto;
import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectManager;
import com.kayple.healthmonitor.exception.ApiException;
import com.kayple.healthmonitor.exception.ErrorCode;
import com.kayple.healthmonitor.mapper.ProjectManagerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.util.Optionals;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;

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

        ProjectManager projectManager = projectManagerService.getNullableProjectManagerByManagerCodeAndProjectCode(manager.getCode(), project.getCode());

        if(!Objects.isNull(projectManager)){
            throw new ApiException(ErrorCode.SAME_MANAGER_ALREADY_EXISTS_IN_SAME_PROJECT);
        }

        ProjectManager newProjectManager = projectManagerService.save(manager, project);
        return projectManagerMapper.toResponse(newProjectManager);
    }

    @Transactional(readOnly = true)
    public Page<ProjectManagerDto.Response> search (Pageable pageable) {
        return projectManagerService.search(pageable).map(projectManagerMapper::toResponse);
    }
}
