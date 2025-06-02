package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.annotation.Facade;
import com.kayple.healthmonitor.dto.ProjectHealthLogDto;
import com.kayple.healthmonitor.mapper.ProjectHealthLogMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Facade
@RequiredArgsConstructor
public class ProjectHealthLogFacade {

    private final ProjectHealthLogService projectHealthLogService;
    private final ProjectHealthLogMapper projectHealthLogMapper;

    @Transactional(readOnly = true)
    public List<ProjectHealthLogDto.Response> getLatestProjectHealthLogs() {
        return projectHealthLogService.getLatestProjectHealthLogs().stream().map(projectHealthLogMapper::toResponse).toList();
    }


}
