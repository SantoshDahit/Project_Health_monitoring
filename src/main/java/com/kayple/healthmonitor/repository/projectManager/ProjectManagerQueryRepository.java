package com.kayple.healthmonitor.repository.projectManager;

import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.QProjectManager;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class ProjectManagerQueryRepository {

    private final JPAQueryFactory queryFactory;

    public List<Manager> findManagersByProjectCode(String projectCode) {
        QProjectManager projectManager = QProjectManager.projectManager;

        return queryFactory
                .select(projectManager.manager)
                .from(projectManager)
                .where(projectManager.project.code.eq(projectCode))
                .fetch();
    }
}
