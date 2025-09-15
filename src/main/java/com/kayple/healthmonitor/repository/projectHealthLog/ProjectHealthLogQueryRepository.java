package com.kayple.healthmonitor.repository.projectHealthLog;

import com.kayple.healthmonitor.entity.ProjectHealthLog;

import com.kayple.healthmonitor.entity.QProjectHealthLog;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class ProjectHealthLogQueryRepository {

    private final JPAQueryFactory queryFactory;
    QProjectHealthLog healthLog = QProjectHealthLog.projectHealthLog;

    public List<ProjectHealthLog> findTopNByProjectIdOrderByCreatedAtDesc(String projectCode, int n) {
        return queryFactory
                .selectFrom(healthLog)
                .where(healthLog.project.code.eq(projectCode))
                .orderBy(healthLog.createdAt.desc())
                .limit(n)
                .fetch();
    }


    public List<ProjectHealthLog> findAllLatestHealthLogs() {
        return queryFactory
                .selectFrom(healthLog)
                .where(healthLog.code.in(
                        JPAExpressions
                                .select(healthLog.code.max())
                                .from(healthLog)
                                .where(healthLog.createdAt.in(
                                        JPAExpressions
                                                .select(healthLog.createdAt.max())
                                                .from(healthLog)
                                                .groupBy(healthLog.project.code)
                                ))
                                .groupBy(healthLog.project.code)
                ))
                .fetch();
    }
}