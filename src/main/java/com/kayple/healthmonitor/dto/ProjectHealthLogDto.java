package com.kayple.healthmonitor.dto;

import com.kayple.healthmonitor.constant.HealthStatus;
import lombok.Getter;

import java.time.LocalDateTime;

public class ProjectHealthLogDto {

    public record PostRequest(
            String projectCode,
            HealthStatus status,
            int responseTimeMs
    ) {}

    @Getter
    public static class Response{
        private String code;
        private ProjectDto.Response project;
        private HealthStatus status;
        private int responseTimeMs;
        private LocalDateTime createAt;
        private LocalDateTime updateAt;
    }
}
