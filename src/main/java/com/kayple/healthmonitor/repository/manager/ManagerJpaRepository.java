package com.kayple.healthmonitor.repository.manager;

import com.kayple.healthmonitor.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ManagerJpaRepository extends JpaRepository<Manager, String> {
    Optional<Manager> findByCode(String code);

    Optional<Manager> findByEmail(String email);

    void deleteByCode(String code);
}
