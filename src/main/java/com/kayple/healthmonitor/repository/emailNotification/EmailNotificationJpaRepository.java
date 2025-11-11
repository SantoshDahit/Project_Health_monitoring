package com.kayple.healthmonitor.repository.emailNotification;

import com.kayple.healthmonitor.entity.EmailNotification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailNotificationJpaRepository extends JpaRepository<EmailNotification, String> {
}
