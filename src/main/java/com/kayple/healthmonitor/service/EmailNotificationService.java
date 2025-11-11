package com.kayple.healthmonitor.service;

import com.kayple.healthmonitor.entity.EmailNotification;
import com.kayple.healthmonitor.repository.emailNotification.EmailNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmailNotificationService {

    private final EmailNotificationRepository emailNotificationRepository;

    @Transactional
    public void sendNotification(String email, String title, String subject){
        EmailNotification emailNotification = new EmailNotification(email, title, subject);
        emailNotificationRepository.save(emailNotification);
    }
}
