package com.kayple.healthmonitor.repository.projectManager;

import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.ProjectManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ProjectManagerRepository {

    ProjectManager save(ProjectManager projectManager);

    Page<ProjectManager> search(Pageable pageable);

    Optional<ProjectManager> findByManagerCodeAndProjectCode(String managerCode, String projectCode);

    List<Manager> findManagersByProjectCode(String projectCode);

    Optional<ProjectManager> findByCode(String code);

    void deleteByCode(String code);
}
