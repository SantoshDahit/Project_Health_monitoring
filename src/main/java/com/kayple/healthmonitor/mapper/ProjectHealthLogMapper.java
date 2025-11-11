package com.kayple.healthmonitor.mapper;

import com.kayple.healthmonitor.dto.ProjectDto;
import com.kayple.healthmonitor.dto.ProjectHealthLogDto;
import com.kayple.healthmonitor.dto.ProjectStatusDto;
import com.kayple.healthmonitor.entity.ProjectHealthLog;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class ProjectHealthLogMapper extends BaseMapper<ProjectHealthLog, ProjectHealthLogDto> {
    private final ProjectMapper projectMapper;

    protected ProjectHealthLogMapper(ModelMapper modelMapper, ProjectMapper projectMapper) {
        super(modelMapper, ProjectHealthLog.class);
        this.registerDtoMapping(ProjectHealthLogDto.class);
        this.registerDtoMapping(ProjectHealthLogDto.Response.class);
        this.projectMapper = projectMapper;
    }

    public ProjectHealthLogDto toDto(ProjectHealthLog projectHealthLog) {
        return super.toDto(projectHealthLog, ProjectHealthLogDto.class);
    }
    public ProjectHealthLogDto.Response toResponse(ProjectHealthLog projectHealthLog) {
        return super.toDto(projectHealthLog, ProjectHealthLogDto.Response.class);
    }

    public ProjectStatusDto toProjectStatusDto(ProjectHealthLog projectHealthLog) {
        ProjectDto.Response projectResponse = projectMapper.toResponse(projectHealthLog.getProject());

        return new ProjectStatusDto(
                projectResponse,
                projectHealthLog.getStatus(),
                projectHealthLog.getResponseTimeMs(),
                projectHealthLog.getCreatedAt()
        );
    }
}
