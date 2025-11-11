package com.kayple.healthmonitor.repository.manager;

import com.kayple.healthmonitor.entity.Manager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ManagerRepository {
    Optional<Manager> findByCode(String code);
    Manager save (Manager manager);
    Page<Manager> findAll(Pageable pageable);

    Optional<Manager> findByEmail(String email);

    void deleteByCode(String code);
}
