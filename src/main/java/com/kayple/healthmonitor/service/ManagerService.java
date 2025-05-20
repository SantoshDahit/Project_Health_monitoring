package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.entity.Manager;
import com.kayple.healthmonitor.repository.manager.ManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ManagerService {

    private final ManagerRepository managerRepository;

    @Transactional
    public Manager save (String email, String name) {
        Manager manager = new Manager(email, name);
        return managerRepository.save(manager);
    }

    @Transactional(readOnly = true)
    public Page<Manager> search (Pageable pageable) {
        return managerRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Manager getByCode(String code){
        return managerRepository.findByCode(code).orElseThrow(() -> new IllegalArgumentException("manager not found"));
    }

}
