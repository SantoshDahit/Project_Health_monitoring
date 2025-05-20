package com.kayple.healthmonitor.controller;

import com.kayple.healthmonitor.dto.ProjectManagerDto;
import com.kayple.healthmonitor.service.ProjectManagerFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/v1/projects-managers")
@RestController
public class ProjectManagerController {

    private final ProjectManagerFacade projectManagerFacade;

    @PostMapping
    public ProjectManagerDto.Response save (@Valid @RequestBody ProjectManagerDto.PostRequest postRequest) {
        return projectManagerFacade.save(postRequest);
    }

    @GetMapping("/search")
    public Page<ProjectManagerDto.Response> search (Pageable pageable) {
        return projectManagerFacade.search(pageable);
    }
}
