package com.kayple.healthmonitor.mapper;

import com.kayple.healthmonitor.dto.ProjectManagerDto;
import com.kayple.healthmonitor.entity.ProjectManager;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class ProjectManagerMapper extends BaseMapper<ProjectManager, ProjectManagerDto>{

    protected ProjectManagerMapper(ModelMapper modelMapper){
        super(modelMapper, ProjectManager.class);
        this.registerDtoMapping(ProjectManagerDto.class);
        this.registerDtoMapping(ProjectManagerDto.Response.class);
    }

    public ProjectManagerDto toDto(ProjectManager projectManager){
        return super.toDto(projectManager, ProjectManagerDto.class);
    }

    public ProjectManagerDto.Response toResponse(ProjectManager projectManager) {
        return super.toDto(projectManager, ProjectManagerDto.Response.class);
    }
}
