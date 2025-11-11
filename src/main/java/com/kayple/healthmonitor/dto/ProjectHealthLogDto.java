package com.kayple.healthmonitor.dto;

import com.kayple.healthmonitor.constant.HealthStatus;
import lombok.Getter;

import java.time.LocalDateTime;

public class ProjectHealthLogDto {

    @Getter
    public static class Response{
        private String code;
        private HealthStatus status;
        public ProjectDto.Response project;
        private int responseTimeMs;
        public LocalDateTime createdAt;

    }

}
