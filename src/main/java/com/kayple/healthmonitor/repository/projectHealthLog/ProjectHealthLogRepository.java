package com.kayple.healthmonitor.repository.projectHealthLog;

import com.kayple.healthmonitor.entity.ProjectHealthLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ProjectHealthLogRepository {

    ProjectHealthLog save(ProjectHealthLog projectHealthLog);

    Page<ProjectHealthLog> search(Pageable pageable);

    Optional<ProjectHealthLog> findByCode(String code);

    List<ProjectHealthLog> findTopNByProjectIdOrderByCreatedAtDesc(String projectCode, int n);

    void deleteAllByCreatedAtBefore(LocalDateTime dateTime);

    List<ProjectHealthLog> findLatestLogForEachProject();
}
