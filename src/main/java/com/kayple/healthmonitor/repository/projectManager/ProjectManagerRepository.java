package com.kayple.healthmonitor.repository.projectManager;

import com.kayple.healthmonitor.entity.ProjectManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectManagerRepository {

    ProjectManager save (ProjectManager projectManager);
    Page<ProjectManager> search(Pageable pageable);
}
