package com.kayple.healthmonitor.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

import java.time.LocalDateTime;

public class ProjectManagerDto {

    public record PostRequest(
            @NotBlank String managerCode,
            @NotBlank String projectCode
    ){}

    @Getter
    public static class Response{
        private String code;
        private ManagerDto.Response manager;
        public ProjectDto.Response project;
        public LocalDateTime createdAt;
        public LocalDateTime updatedAt;
    }
}
