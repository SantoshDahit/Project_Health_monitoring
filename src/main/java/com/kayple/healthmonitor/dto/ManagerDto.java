package com.kayple.healthmonitor.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kayple.healthmonitor.common.SystemContext;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;


import java.time.LocalDateTime;

public class ManagerDto {

    public record PostRequest(
            @NotBlank String email,
            @NotBlank String name
    ){}

    @Getter
    public static class Response{
        private String code;
        private String email;
        private String name;
        @JsonFormat(pattern = SystemContext.DATE_TIME_FORMAT)
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}
