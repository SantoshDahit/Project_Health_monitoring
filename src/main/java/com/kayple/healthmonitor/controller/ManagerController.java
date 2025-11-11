package com.kayple.healthmonitor.controller;

import com.kayple.healthmonitor.dto.ManagerDto;
import com.kayple.healthmonitor.service.ManagerFacade;
import com.kayple.healthmonitor.service.ManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/managers")
public class ManagerController {


    private final ManagerFacade managerFacade;
    private final ManagerService managerService;

    @PostMapping
    public ManagerDto.Response save (@Validated @RequestBody ManagerDto.PostRequest postRequest) {
        return managerFacade.save(postRequest);
    }

    @GetMapping("/search")
    public Page<ManagerDto.Response> search (Pageable pageable) {
        return managerFacade.search(pageable);
    }

    @GetMapping("/{managerCode}")
    public ManagerDto.Response getByCode(@PathVariable String managerCode){
        return managerFacade.getByCode(managerCode);
    }

    @DeleteMapping("/{managerCode}")
    public void delete (@PathVariable String managerCode){
        managerService.deleteManager(managerCode);
    }


}
