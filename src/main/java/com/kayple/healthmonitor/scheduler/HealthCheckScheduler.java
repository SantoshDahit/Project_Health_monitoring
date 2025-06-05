package com.kayple.healthmonitor.scheduler;

import com.kayple.healthmonitor.constant.HealthStatus;
import com.kayple.healthmonitor.dto.ProjectHealthRedisLogDto;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.service.ProjectHealthLogService;
import com.kayple.healthmonitor.service.ProjectService;
import com.kayple.healthmonitor.service.RedisHealthCacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class HealthCheckScheduler {

    private final ProjectService projectService;
    private final ProjectHealthLogService projectHealthLogService;
    private final RedisHealthCacheService redisHealthCacheService;

    @Scheduled(fixedRate = 60000)
    public void checkAllProjectsHealth() {
        List<Project> projects = projectService.getAllProjectsOnlyMonitoring();

        for (Project project : projects) {
            String domainName = project.getDomainName();
            String healthUrl = domainName + "/actuator/health/liveness";
            HealthStatus status;
            int responseTimeMs;

            try {
                long start = System.currentTimeMillis();
                ResponseEntity<String> response = new RestTemplate().getForEntity(healthUrl, String.class);
                long end = System.currentTimeMillis();
                responseTimeMs = (int) (end - start);
                if (response.getStatusCode().is2xxSuccessful() && Objects.requireNonNull(response.getBody()).contains("\"status\":\"UP\"")) {
                    status = HealthStatus.UP;
                } else {
                    status = HealthStatus.DOWN;
                }
            } catch (Exception e) {
                status = HealthStatus.DOWN;
                responseTimeMs = -1;
            }
//            projectHealthLogService.save(project, status, responseTimeMs);

            redisHealthCacheService.saveLatestStatus(project.getCode(), new ProjectHealthRedisLogDto(
                    project.getCode(),
                    status,
                    responseTimeMs,
                    LocalDateTime.now()
            ));

        }
    }

    @Scheduled(cron = "0 55 18 * * *")
    public void deleteOldProjectHealthLogs() {
        projectHealthLogService.deleteLogsOlderThanDays(1);
    }
}
