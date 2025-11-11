package com.kayple.healthmonitor.repository.project;

import com.kayple.healthmonitor.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository {

    Project save(Project project);

    Page<Project> search(Pageable pageable);

    Optional<Project> findByCode(String code);

    Optional<Project> findByDomainName(String domainName);

    List<Project> findAll();

    List<Project> findAllProjectIsMonitoringTrue();

    void deleteByCode(String code);
}
