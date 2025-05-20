package com.kayple.healthmonitor.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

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


    public Manager(String email, String name){
        this.code = UUID.randomUUID().toString();
        this.email = email;
        this.name = name;
    }

}
