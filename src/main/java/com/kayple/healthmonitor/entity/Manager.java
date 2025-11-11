package com.kayple.healthmonitor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "manager")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Manager extends BaseEntity{

    @Id
    @Column(name = "code", updatable = false, nullable = false)
    private String code;

    @Column(name = "email")
    private String email;

    @Column(name = "name")
    private String name;

    @OneToMany(mappedBy = "manager", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectManager> projectManagers = new ArrayList<>();

    public Manager(String email, String name){
        this.code = UUID.randomUUID().toString();
        this.email = email;
        this.name = name;
    }

}
