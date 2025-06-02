package com.kayple.healthmonitor.controller;

import com.kayple.healthmonitor.dto.ProjectHealthLogDto;
import com.kayple.healthmonitor.service.ProjectHealthLogFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/project-health-logs")
public class ProjectHealthLogController {
    private final ProjectHealthLogFacade projectHealthLogFacade;

    @GetMapping()
    public List<ProjectHealthLogDto.Response> getLatestProjectHealthOfEachProject() {
        return projectHealthLogFacade.getLatestProjectHealthLogs();
    }
}
