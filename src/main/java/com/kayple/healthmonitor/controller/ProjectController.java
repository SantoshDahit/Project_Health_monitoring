package com.kayple.healthmonitor.controller;

import com.kayple.healthmonitor.dto.ProjectDto;
import com.kayple.healthmonitor.service.ProjectFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/projects")
public class ProjectController {

    private final ProjectFacade projectFacade;

    @PostMapping
    public ProjectDto.Response save (@Valid @RequestBody ProjectDto.PostRequest postRequest) {
        return projectFacade.save(postRequest);
    }

    @GetMapping("/search")
    public Page<ProjectDto.Response> search (Pageable pageable) {
        return projectFacade.search(pageable);
    }
}
