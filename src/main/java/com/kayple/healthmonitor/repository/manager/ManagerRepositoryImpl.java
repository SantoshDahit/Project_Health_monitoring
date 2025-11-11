package com.kayple.healthmonitor.repository.manager;

import com.kayple.healthmonitor.entity.Manager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ManagerRepositoryImpl implements ManagerRepository {
    private final ManagerJpaRepository managerJpaRepository;

    @Override
    public Optional<Manager> findByCode(String code) {
        return managerJpaRepository.findByCode(code);
    }

    @Override
    public Manager save(Manager manager) {
        return managerJpaRepository.save(manager);
    }

    @Override
    public Page<Manager> findAll(Pageable pageable) {
        return managerJpaRepository.findAll(pageable);
    }

    @Override
    public Optional<Manager> findByEmail(String email) {
        return managerJpaRepository.findByEmail(email);
    }

    @Override
    public void deleteByCode(String code) {
        managerJpaRepository.deleteByCode(code);
    }
}
