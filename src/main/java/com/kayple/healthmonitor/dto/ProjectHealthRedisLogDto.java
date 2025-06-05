package com.kayple.healthmonitor.dto;

import com.kayple.healthmonitor.constant.HealthStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class ProjectHealthRedisLogDto {

    private String projectCode;
    private HealthStatus status;
    private int responseTimeMs;
    private LocalDateTime checkedAt;
}
