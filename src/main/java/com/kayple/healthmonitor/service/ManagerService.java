package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.entity.Project;
import com.kayple.healthmonitor.exception.ApiException;
import com.kayple.healthmonitor.exception.ErrorCode;
import com.kayple.healthmonitor.repository.manager.ManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class ManagerService {

    private final ManagerRepository managerRepository;

    @Transactional
    public Manager save (String email, String name) {
        Manager manager = getNullableManagerByEmail(email);
        if (!Objects.isNull(manager)) {
            throw new ApiException(ErrorCode.MANAGER_ALREADY_EXIST);
        }
        Manager newManager = new Manager(email, name);
        return managerRepository.save(newManager);
    }

    @Transactional(readOnly = true)
    public Page<Manager> search (Pageable pageable) {
        return managerRepository.findAll(pageable);
    }


    @Transactional(readOnly = true)
    public Manager getByCode(String code){
        return managerRepository.findByCode(code).orElseThrow(() -> new ApiException(ErrorCode.MANAGER_NOT_FOUND));
    }

    @Transactional(readOnly = true)
    public Manager getNullableManagerByEmail(String code){
        return managerRepository.findByEmail(code).orElse(null);
    }

    @Transactional
    public void deleteManager(String code) {
        managerRepository.deleteByCode(code);
    }

}
