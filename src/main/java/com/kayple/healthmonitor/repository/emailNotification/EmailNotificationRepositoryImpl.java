package com.kayple.healthmonitor.repository.emailNotification;

import com.kayple.healthmonitor.entity.EmailNotification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class EmailNotificationRepositoryImpl implements EmailNotificationRepository {

    private final EmailNotificationJpaRepository emailNotificationJpaRepository;

    @Override
    public EmailNotification save(EmailNotification emailNotification) {
        return emailNotificationJpaRepository.save(emailNotification);
    }
}
