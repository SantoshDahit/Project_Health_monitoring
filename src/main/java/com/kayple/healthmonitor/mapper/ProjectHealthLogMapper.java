package com.kayple.healthmonitor.mapper;

import com.kayple.healthmonitor.dto.ProjectHealthLogDto;
import com.kayple.healthmonitor.entity.ProjectHealthLog;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class ProjectHealthLogMapper extends BaseMapper<ProjectHealthLog, ProjectHealthLogDto> {
    protected ProjectHealthLogMapper(ModelMapper modelMapper) {
        super(modelMapper, ProjectHealthLog.class);
        this.registerDtoMapping(ProjectHealthLogDto.class);
        this.registerDtoMapping(ProjectHealthLogDto.Response.class);
    }

    public ProjectHealthLogDto toDto(ProjectHealthLog projectHealthLog) {
        return super.toDto(projectHealthLog, ProjectHealthLogDto.class);
    }

    public ProjectHealthLogDto.Response toResponse(ProjectHealthLog projectHealthLog) {
        return super.toDto(projectHealthLog, ProjectHealthLogDto.Response.class);
    }
}
