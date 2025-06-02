package com.kayple.healthmonitor.repository.projectHealthLog;

import com.kayple.healthmonitor.entity.ProjectHealthLog;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProjectHealthLogRepositoryImpl implements ProjectHealthLogRepository {

    private final ProjectHealthLogJpaRepository projectHealthLogJpaRepository;
    private final ProjectHealthLogQueryRepository projectHealthLogQueryRepository;

    @Override
    public ProjectHealthLog save(ProjectHealthLog projectHealthLog) {
        return projectHealthLogJpaRepository.save(projectHealthLog);
    }

    @Override
    public Page<ProjectHealthLog> search(Pageable pageable) {
        return projectHealthLogJpaRepository.findAll(pageable);
    }

    @Override
    public Optional<ProjectHealthLog> findByCode(String code) {
        return projectHealthLogJpaRepository.findByCode(code);
    }

    @Override
    public List<ProjectHealthLog> findTopNByProjectIdOrderByCreatedAtDesc(String projectCode, int n) {
        return projectHealthLogQueryRepository.findTopNByProjectIdOrderByCreatedAtDesc(projectCode, n);
    }

    @Override
    public void deleteAllByCreatedAtBefore(LocalDateTime dateTime) {
        projectHealthLogJpaRepository.deleteAllByCreatedAtBefore(dateTime);
    }

    @Override
    public List<ProjectHealthLog> findLatestLogForEachProject() {
        return projectHealthLogQueryRepository.findLatestLogForEachProject();
    }
}
