package com.kayple.healthmonitor.repository.project;

import com.kayple.healthmonitor.entity.Project;
import com.querydsl.core.QueryFactory;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.kayple.healthmonitor.entity.QProject.project;

@Repository
@RequiredArgsConstructor
public class ProjectQueryRepository {

    private final JPAQueryFactory queryFactory;
    public List<Project> findAllProjectIsMonitoringTrue(){
        return queryFactory
                .selectFrom(project)
                .where(
                        project.isMonitoring.isTrue()
                )
                .fetch();
    }
}
