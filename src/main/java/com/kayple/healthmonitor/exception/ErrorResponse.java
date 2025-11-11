package com.kayple.healthmonitor.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kayple.healthmonitor.common.SystemContext;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ErrorResponse {

    private final String message;
    private final String messageEnglish;

    @JsonFormat(pattern = SystemContext.DATE_TIME_FORMAT)
    private final LocalDateTime timestamp;

    public ErrorResponse(ErrorCode errorCode){
        this.message = errorCode.getMessage();
        this.messageEnglish = errorCode.getMessageEnglish();
        this.timestamp = LocalDateTime.now();
    }

}
