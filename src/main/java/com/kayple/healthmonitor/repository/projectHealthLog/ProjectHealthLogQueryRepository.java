package com.kayple.healthmonitor.repository.projectHealthLog;

import com.kayple.healthmonitor.entity.ProjectHealthLog;
import com.kayple.healthmonitor.entity.QProjectHealthLog;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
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

        QProjectHealthLog sub = new QProjectHealthLog("sub");

        // Step 1: Subquery to get latest log per project
        List<Tuple> latestLogs = queryFactory
                .select(sub.project.code, sub.createdAt.max())
                .from(sub)
                .groupBy(sub.project.code)
                .fetch();

        // Step 2: Build a batch condition with anyOf
        List<BooleanExpression> conditions = latestLogs.stream()
                .map(tuple ->
                        projectHealthLog.project.code.eq(tuple.get(0, String.class))
                                .and(projectHealthLog.createdAt.eq(tuple.get(1, LocalDateTime.class)))
                )
                .toList();

        // Step 3: Apply in WHERE clause using anyOf with varargs
        return queryFactory
                .selectFrom(projectHealthLog)
                .where(ExpressionUtils.anyOf(conditions.toArray(new BooleanExpression[0])))
                .fetch();
    }

}
