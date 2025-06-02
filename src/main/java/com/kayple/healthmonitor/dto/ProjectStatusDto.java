package com.kayple.healthmonitor.dto;

import com.kayple.healthmonitor.constant.HealthStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ProjectStatusDto {
    private ProjectDto.Response project;
    private HealthStatus status;
    private int responseTimeMs;
    private LocalDateTime checkedAt;
}