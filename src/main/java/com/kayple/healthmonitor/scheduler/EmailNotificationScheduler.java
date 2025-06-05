package com.kayple.healthmonitor.scheduler;

import com.kayple.healthmonitor.constant.HealthStatus;
import com.kayple.healthmonitor.dto.ProjectHealthRedisLogDto;
import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.service.EmailNotificationService;
import com.kayple.healthmonitor.service.ProjectManagerService;
import com.kayple.healthmonitor.service.ProjectService;
import com.kayple.healthmonitor.service.RedisHealthCacheService;
import com.kayple.healthmonitor.util.EmailUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EmailNotificationScheduler {

    private final EmailNotificationService emailNotificationService;
    private final EmailUtil emailUtil;
    private final ProjectManagerService projectManagerService;
    private final ProjectService projectService;
    private final RedisHealthCacheService redisHealthCacheService;


    @Scheduled(fixedRate = 180000)
    public void sendNotifications() {
        List<Project> projects = projectService.getAllProjectsOnlyMonitoring();

        for (Project project : projects) {
            sendNotificationIfUnstable(project);
        }
    }


    public void sendNotificationIfUnstable(Project project) {
//        List<ProjectHealthLog> recentLogs = projectHealthLogService.getLastNLogs(project.getCode(), 10);
        List<ProjectHealthRedisLogDto> recentLogs = redisHealthCacheService.getHealthLogs(project.getCode());

        long downCount = recentLogs.stream()
                .filter(log -> log.getStatus() == HealthStatus.DOWN)
                .count();

        if (downCount > 2) {
            List<Manager> managerList = projectManagerService.getManagerListByProjectCode(project.getCode());
            for (Manager manager : managerList) {
                String title = "⚠️ Health Alert: Project " + project.getName();
                String subject = String.format(
                        """
                                Dear %s,
                                
                                Project [%s] has failed health checks.
                                Please check the health endpoint at %s
                                
                                Regards,
                                Health Monitor System""",
                        manager.getName(),
                        project.getName(),
                        project.getDomainName()
                );

                emailNotificationService.sendNotification(manager.getEmail(), title, subject);
                emailUtil.sendEmail(manager.getEmail(), title, subject);
            }
        }


    }
}
