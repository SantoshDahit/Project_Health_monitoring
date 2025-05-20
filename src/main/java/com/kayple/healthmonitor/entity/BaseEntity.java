package com.kayple.healthmonitor.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kayple.healthmonitor.common.SystemContext;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

import static lombok.AccessLevel.PROTECTED;

@Getter
@MappedSuperclass
@SuperBuilder
@NoArgsConstructor(access = PROTECTED)
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    @JsonFormat(pattern = SystemContext.DATE_TIME_FORMAT)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @JsonFormat(pattern = SystemContext.DATE_TIME_FORMAT)
    private LocalDateTime updatedAt;


    @PreUpdate
    public void preUpdate() {this.updatedAt = LocalDateTime.now();}
}
