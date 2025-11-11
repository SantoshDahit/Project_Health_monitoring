package com.kayple.healthmonitor.scheduler;

import com.kayple.healthmonitor.constant.HealthStatus;
import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.entity.ProjectHealthLog;
import com.kayple.healthmonitor.service.EmailNotificationService;
import com.kayple.healthmonitor.service.ProjectHealthLogService;
import com.kayple.healthmonitor.service.ProjectManagerService;
import com.kayple.healthmonitor.service.ProjectService;
import com.kayple.healthmonitor.util.EmailUtil;
import com.kayple.healthmonitor.util.SlackNotificationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EmailNotificationScheduler {

    private final EmailNotificationService emailNotificationService;
    private final EmailUtil emailUtil;
    private final ProjectManagerService projectManagerService;
    private final ProjectService projectService;
    private final ProjectHealthLogService projectHealthLogService;
    private final SlackNotificationUtil slackNotificationUtil;


    @Scheduled(fixedRate = 180000)
    public void sendNotifications() {
        List<Project> projects = projectService.getAllProjectsOnlyMonitoring();

        for (Project project : projects) {
            sendNotificationIfUnstable(project);
        }
    }


    public void sendNotificationIfUnstable(Project project) {
        List<ProjectHealthLog> recentLogs = projectHealthLogService.getLastNLogs(project.getCode(), 10);

        LocalDateTime now = LocalDateTime.now();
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
                                
                                Project *%s* has failed health checks %d times out of the last 10.
                                Checked at: %s
                                
                                Please check the health endpoint at: %s/actuator/health
                                
                                Regards,
                                Health Monitor System
                                _____________________
                                """,
                        manager.getName(),
                        project.getName(),
                        downCount,
                        now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                        project.getDomainName()
                );

                emailNotificationService.sendNotification(manager.getEmail(), title, subject);
                emailUtil.sendEmail(manager.getEmail(), title, subject);
                slackNotificationUtil.sendNotification(subject);
            }
        }

    }
}
