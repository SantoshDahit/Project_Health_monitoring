package com.kayple.healthmonitor.repository.project;

import com.kayple.healthmonitor.entity.Project;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProjectRepositoryImpl implements ProjectRepository {

    private final ProjectJpaRepository projectJpaRepository;
    private final ProjectQueryRepository projectQueryRepository;

    @Override
    public Project save(Project project) {
        return projectJpaRepository.save(project);
    }

    @Override
    public Page<Project> search(Pageable pageable) {
        return projectJpaRepository.findAll(pageable);
    }

    @Override
    public Optional<Project> findByCode(String code) {
        return projectJpaRepository.findByCode(code);
    }

    @Override
    public List<Project> findAll() {
        return projectJpaRepository.findAll();
    }

    @Override
    public List<Project> findAllProjectIsMonitoringTrue() {
        return projectQueryRepository.findAllProjectIsMonitoringTrue();
    }

    @Override
    public Optional<Project> findByDomainName(String domainName) {
        return projectJpaRepository.findByDomainName(domainName);
    }

    @Override
    public void deleteByCode(String code) {
        projectJpaRepository.deleteByCode(code);
    }
}
