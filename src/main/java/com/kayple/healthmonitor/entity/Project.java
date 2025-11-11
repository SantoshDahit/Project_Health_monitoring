package com.kayple.healthmonitor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "project")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Project extends BaseEntity{

    @Id
    @Column(name = "code", updatable = false, nullable = false)
    private String code;

    @Column(name = "name")
    private String name;

    @Column(name = "domain_name")
    private String domainName;

    @Column(name = "is_monitoring")
    private Boolean isMonitoring;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectManager> projectManagers;
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectHealthLog> projectHealthLogs;

    public Project(String name, String domainName, Boolean isMonitoring) {
        this.code = UUID.randomUUID().toString();
        this.name = name;
        this.domainName = domainName;
        this.isMonitoring = isMonitoring;
    }

    public void updateIsMonitoring(Boolean isMonitoring) {
        this.isMonitoring = isMonitoring;
    }

}
