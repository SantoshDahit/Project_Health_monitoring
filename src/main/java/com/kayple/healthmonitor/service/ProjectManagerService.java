package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectManager;
import com.kayple.healthmonitor.exception.ApiException;
import com.kayple.healthmonitor.exception.ErrorCode;
import com.kayple.healthmonitor.repository.projectManager.ProjectManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProjectManagerService {

    private final ProjectManagerRepository projectManagerRepository;

    @Transactional
    public ProjectManager save(Manager manager, Project project) {

        ProjectManager projectManager = new ProjectManager(manager, project);
        return projectManagerRepository.save(projectManager);
    }

    @Transactional(readOnly = true)
    public Page<ProjectManager> search(Pageable pageable) {
        return projectManagerRepository.search(pageable);
    }

    @Transactional(readOnly = true)
    public ProjectManager getNullableProjectManagerByManagerCodeAndProjectCode(String managerCode, String projectCode) {
        return projectManagerRepository.findByManagerCodeAndProjectCode(managerCode, projectCode).orElse(null);
    }

    @Transactional(readOnly = true)
    public ProjectManager getByCode(String code) {
        return projectManagerRepository.findByCode(code).orElseThrow(
                () -> new ApiException(ErrorCode.PROJECT_MANAGEMENT_NOT_FOUND));
    }

    @Transactional(readOnly = true)
    public List<Manager> getManagerListByProjectCode(String projectCode) {
        return projectManagerRepository.findManagersByProjectCode(projectCode);
    }

    @Transactional
    public void deleteProjectManagementByCode(String code) {
        ProjectManager projectManager = getByCode(code);
        projectManagerRepository.deleteByCode(projectManager.getCode());
    }
}
