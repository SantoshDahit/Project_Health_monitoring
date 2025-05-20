package com.kayple.healthmonitor.mapper;

import com.kayple.healthmonitor.dto.ProjectDto;
import com.kayple.healthmonitor.entity.Project;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper extends BaseMapper<Project, ProjectDto> {
    protected ProjectMapper(ModelMapper modelMapper){
        super(modelMapper, Project.class);
        this.registerDtoMapping(ProjectDto.class);
        this.registerDtoMapping(ProjectDto.Response.class);
    }

    public ProjectDto toDto(Project project) {
        return super.toDto(project, ProjectDto.class);
    }

    public ProjectDto.Response toResponse(Project project) {
        return super.toDto(project, ProjectDto.Response.class);
    }
}
