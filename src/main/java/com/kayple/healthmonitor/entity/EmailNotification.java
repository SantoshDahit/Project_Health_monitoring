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
@Table(name = "email_notification")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmailNotification extends BaseEntity {

    @Id
    @Column(name = "code", updatable = false, nullable = false)
    private String code;

    @Column(name = "email")
    private String email;

    @Column(name = "title")
    private String title;

    @Column(name = "subject", columnDefinition = "TEXT")
    private String subject;

    public EmailNotification(String email, String title, String subject) {
        this.code = UUID.randomUUID().toString();
        this.email = email;
        this.title = title;
        this.subject = subject;
    }

}
