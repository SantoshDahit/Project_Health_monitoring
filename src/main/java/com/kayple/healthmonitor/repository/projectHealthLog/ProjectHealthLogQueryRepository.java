package com.kayple.healthmonitor.repository.projectHealthLog;

import com.kayple.healthmonitor.entity.ProjectHealthLog;

import com.kayple.healthmonitor.entity.QProjectHealthLog;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.kayple.healthmonitor.entity.QProjectHealthLog.projectHealthLog;

@RequiredArgsConstructor
@Repository
public class ProjectHealthLogQueryRepository {

    private final JPAQueryFactory queryFactory;


    public List<ProjectHealthLog> findTopNByProjectIdOrderByCreatedAtDesc(String projectCode, int n) {
        return queryFactory
                .selectFrom(projectHealthLog)
                .where(projectHealthLog.project.code.eq(projectCode))
                .orderBy(projectHealthLog.createdAt.desc())
                .limit(n)
                .fetch();
    }

    public List<ProjectHealthLog> findLatestLogForEachProject() {
        QProjectHealthLog subLog = new QProjectHealthLog("subLog");

        return queryFactory
                .selectFrom(projectHealthLog)
                .where(
                        projectHealthLog.createdAt.eq(
                                JPAExpressions
                                        .select(subLog.createdAt.max())
                                        .from(subLog)
                                        .where(subLog.project.code.eq(projectHealthLog.project.code))
                        )
                )
                .fetch();

    }

}
