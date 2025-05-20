package com.kayple.healthmonitor.mapper;

import com.kayple.healthmonitor.dto.ManagerDto;
import com.kayple.healthmonitor.entity.Manager;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class ManagerMapper extends BaseMapper<Manager, ManagerDto> {

    protected ManagerMapper(ModelMapper modelMapper) {
        super(modelMapper, Manager.class);
        this.registerDtoMapping(ManagerDto.class);
        this.registerDtoMapping(ManagerDto.Response.class);
    }

    public ManagerDto toDto(Manager manager) {
        return super.toDto(manager, ManagerDto.class);
    }

    public ManagerDto.Response toResponse(Manager manager) {
        return super.toDto(manager, ManagerDto.Response.class);
    }
}
