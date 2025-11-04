package com.aseuro.Conditional.Bean.Loading.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "notification.sms", name = "enabled", havingValue = "true")
public class SmsService implements NotificationChannel {

    private static final Logger logger = LoggerFactory.getLogger(SmsService.class);

    @Override
    public void sendNotification(String recipient, String message) {
        logger.info("Sending SMS to {}: {}", recipient, message);
    }
}
