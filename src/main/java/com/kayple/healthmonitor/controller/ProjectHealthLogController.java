package com.kayple.healthmonitor.controller;

import com.kayple.healthmonitor.dto.ProjectHealthLogDto;
import com.kayple.healthmonitor.service.ProjectHealthLogFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping()
public class ProjectHealthLogController {

    private final ProjectHealthLogFacade projectHealthLogFacade;

//    @PostMapping("/check/domain")
//    public ProjectHealthLogDto.Response save (@RequestParam String domainName){
//        return projectHealthLogFacade.performHealthCheck(domainName);
//    }
}
