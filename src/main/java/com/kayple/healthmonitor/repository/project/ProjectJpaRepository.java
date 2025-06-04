package com.kayple.healthmonitor.repository.project;

import com.kayple.healthmonitor.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectJpaRepository extends JpaRepository<Project, String> {
    Optional<Project> findByCode(String code);

    Optional<Project> findByDomainName(String domainName);

    void deleteByCode(String code);

}
