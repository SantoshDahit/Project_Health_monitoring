package com.kayple.healthmonitor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "project_manager")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectManager extends BaseEntity{

    @Id
    @Column(name = "code", nullable = false, updatable = false)
    private String code;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_code")
    private Manager manager;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_code")
    private Project project;

    public ProjectManager(Manager manager, Project project){
        this.code = UUID.randomUUID().toString();
        this.manager = manager;
        this.project = project;
    }

}
