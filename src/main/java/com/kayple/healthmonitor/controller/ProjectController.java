package com.kayple.healthmonitor.controller;

import com.kayple.healthmonitor.dto.ProjectDto;
import com.kayple.healthmonitor.dto.ProjectHealthRedisLogDto;
import com.kayple.healthmonitor.dto.ProjectStatusDto;
import com.kayple.healthmonitor.service.ProjectFacade;
import com.kayple.healthmonitor.service.ProjectService;
import com.kayple.healthmonitor.service.RedisHealthCacheService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/projects")
public class ProjectController {

    private final ProjectFacade projectFacade;
    private final ProjectService projectService;
    private final RedisHealthCacheService redisHealthCacheService;

    @PostMapping
    public ProjectDto.Response save(@Valid @RequestBody ProjectDto.PostRequest postRequest) {
        return projectFacade.save(postRequest);
    }

    @GetMapping("/search")
    public Page<ProjectDto.Response> search(Pageable pageable) {
        return projectFacade.search(pageable);
    }

    @GetMapping("/status")
    public List<ProjectStatusDto> getAllProjectStatus() {
        return projectFacade.getAllProjectsStatus();
    }

    @GetMapping("/status/{projectCode}")
    public ProjectStatusDto getProjectStatus(@PathVariable String projectCode) {
        return projectFacade.getProjectStatusByCode(projectCode);
    }

    @PatchMapping("/{projectCode}")
    public ProjectDto.Response update(@PathVariable String projectCode, @RequestBody ProjectDto.PatchRequest patchRequest) {
        return projectFacade.update(projectCode, patchRequest);
    }

    @DeleteMapping("/{projectCode}")
    public void delete(@PathVariable String projectCode) {
        projectService.delete(projectCode);
    }

    @GetMapping("/redis/{projectCode}")
    public ResponseEntity<?> checkRedisLogs(@PathVariable String projectCode) {
        List<ProjectHealthRedisLogDto> logs = redisHealthCacheService.getHealthLogs(projectCode);
        return ResponseEntity.ok(logs);
    }
}
