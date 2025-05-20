package com.kayple.healthmonitor.entity;

import com.kayple.healthmonitor.constant.HealthStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "project_health_log")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectHealthLog extends BaseEntity{

    @Id
    @Column(name = "code")
    private String code;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "project_code", nullable = false)
    private Project project;

    @Enumerated(EnumType.STRING)
    private HealthStatus status;

    @Column(name = "response_time_ms")
    private int responseTimeMs;

    public ProjectHealthLog(Project project, HealthStatus status, int responseTimeMs){
        this.code = UUID.randomUUID().toString();
        this.project = project;
        this.status = status;
        this.responseTimeMs = responseTimeMs;
    }

}
