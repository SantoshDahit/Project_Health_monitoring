package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.annotation.Facade;
import com.kayple.healthmonitor.dto.ManagerDto;
import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.mapper.ManagerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

@Facade
@RequiredArgsConstructor
public class ManagerFacade {

    private final ManagerService managerService;
    private final ManagerMapper managerMapper;

    @Transactional
    public ManagerDto.Response save (ManagerDto.PostRequest postRequest) {
        Manager manager = managerService.save(postRequest.email(), postRequest.name());

        return managerMapper.toResponse(manager);
    }

    @Transactional(readOnly = true)
    public Page<ManagerDto.Response> search (Pageable pageable){
        return managerService.search(pageable).map(managerMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ManagerDto.Response getByCode (String code){

        return managerMapper.toResponse(managerService.getByCode(code));
    }
}
