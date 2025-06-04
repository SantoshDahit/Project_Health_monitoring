package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.exception.ApiException;
import com.kayple.healthmonitor.exception.ErrorCode;
import com.kayple.healthmonitor.repository.project.ProjectJpaRepository;
import com.kayple.healthmonitor.repository.project.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectJpaRepository projectJpaRepository;

    @Transactional
    public Project save(String name, String domainName, Boolean isMonitoring) {

        Project project = getNullableProjectByDomainName(domainName);
        if (!Objects.isNull(project)) {
            throw new ApiException(ErrorCode.PROJECT_ALREADY_EXIST);
        }

        Project newProject = new Project(name, domainName, isMonitoring);
        return projectRepository.save(newProject);
    }

    @Transactional(readOnly = true)
    public Page<Project> search(Pageable pageable) {
        return projectRepository.search(pageable);
    }

    @Transactional(readOnly = true)
    public Project getByCode(String code) {
        return projectJpaRepository.findByCode(code).orElseThrow(() -> new ApiException(ErrorCode.PROJECT_NOT_FOUND));
    }

    @Transactional(readOnly = true)
    public Project getNullableProjectByDomainName(String domainName) {
        return projectRepository.findByDomainName(domainName).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Project> getAllProjectsOnlyMonitoring() {
        return projectRepository.findAllProjectIsMonitoringTrue();
    }

    @Transactional
    public Project updateMonitoring(String code, Boolean isMonitoring) {
        Project project = getByCode(code);
        project.updateIsMonitoring(isMonitoring);
        return projectRepository.save(project);

    }


    @Transactional
    public void delete(String code) {
        Project project = getByCode(code);
        projectRepository.deleteByCode(project.getCode());
    }


}
