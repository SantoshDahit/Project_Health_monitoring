package com.kayple.healthmonitor.repository.projectManager;

import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.ProjectManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProjectManagerRepositoryImpl implements ProjectManagerRepository {

    private final ProjectManagerJpaRepository projectManagerJpaRepository;
    private final ProjectManagerQueryRepository projectManagerQueryRepository;

    @Override
    public ProjectManager save(ProjectManager projectManager) {
        return projectManagerJpaRepository.save(projectManager);
    }

    @Override
    public Page<ProjectManager> search(Pageable pageable) {
        return projectManagerJpaRepository.findAll(pageable);
    }

    @Override
    public Optional<ProjectManager> findByManagerCodeAndProjectCode(String managerCode, String projectCode) {
        return projectManagerJpaRepository.findByManagerCodeAndProjectCode(managerCode, projectCode);
    }

    @Override
    public List<Manager> findManagersByProjectCode(String projectCode) {
        return projectManagerQueryRepository.findManagersByProjectCode(projectCode);
    }

    @Override
    public Optional<ProjectManager> findByCode(String code) {
        return projectManagerJpaRepository.findByCode(code);
    }

    @Override
    public void deleteByCode(String code) {
        projectManagerJpaRepository.deleteByCode(code);
    }
}
