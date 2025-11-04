package com.aseuro.Conditional.Bean.Loading.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "notification.email", name = "enabled", havingValue = "true")
public class EmailService implements NotificationChannel {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    @Override
    public void sendNotification(String recipient, String message) {
        logger.info("Sending Email to {}: {}", recipient, message);
    }
}
