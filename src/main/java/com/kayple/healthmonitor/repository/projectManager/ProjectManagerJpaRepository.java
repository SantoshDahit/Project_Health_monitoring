package com.kayple.healthmonitor.repository.projectManager;

import com.kayple.healthmonitor.entity.ProjectManager;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectManagerJpaRepository extends JpaRepository<ProjectManager, String> {
    Optional<ProjectManager> findByManagerCodeAndProjectCode(String managerCode, String projectCode);

    Optional<ProjectManager> findByCode(String code);

    void deleteByCode(String code);
}
