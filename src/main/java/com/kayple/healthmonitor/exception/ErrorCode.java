package com.kayple.healthmonitor.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR,
            "처리 도중 서버에서 문제가 발생하였습니다.",
            "A server error occurred while processing the request."),

    //404 NotFound
    MANAGER_NOT_FOUND(HttpStatus.NOT_FOUND,
            "담당자 찾을 수 없습니다.",
            "Manager not found"),

    PROJECT_NOT_FOUND(HttpStatus.NOT_FOUND,
            "프로젝트 찾을 수 없습니다.",
            "Project not found"),


    MANAGER_ALREADY_EXIST(HttpStatus.NOT_FOUND,
            "담당자 이미 있습니다.",
            "Manager already exist"),

    PROJECT_ALREADY_EXIST(HttpStatus.NOT_FOUND,
            "프로젝트 이미 있습니다.",
            "Project already exist"),

    SAME_MANAGER_ALREADY_EXISTS_IN_SAME_PROJECT(HttpStatus.NOT_FOUND,
            "이 관리자는 이 프로젝트에 이미 존재합니다.",
            "This manager already exists in this project."),
    ;


    private final HttpStatus httpStatus;
    private final String message;
    private final String messageEnglish;
}
