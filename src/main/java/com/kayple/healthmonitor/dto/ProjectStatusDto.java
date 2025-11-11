package com.kayple.healthmonitor.dto;

import com.kayple.healthmonitor.constant.HealthStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@AllArgsConstructor
@Getter
public class ProjectStatusDto {
    private ProjectDto.Response project;
    private HealthStatus status;
    private int responseTimeMs;
    private LocalDateTime checkedAt;
}