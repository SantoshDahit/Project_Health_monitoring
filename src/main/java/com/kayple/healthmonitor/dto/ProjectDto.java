package com.kayple.healthmonitor.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDateTime;

public class ProjectDto {

    public record PostRequest(
            @NotBlank String name,
            @NotBlank String domainName,
            @NotNull Boolean isMonitoring
    ) {
    }

    public record PatchRequest(
            Boolean isMonitoring
    ){}

    @Getter
    public static class Response {
        private String code;
        private String name;
        private String domainName;
        private Boolean isMonitoring;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}
