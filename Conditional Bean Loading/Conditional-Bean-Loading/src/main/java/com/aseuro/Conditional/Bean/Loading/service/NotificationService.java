package com.aseuro.Conditional.Bean.Loading.service;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);
    private final List<NotificationChannel> channels;

    public NotificationService(List<NotificationChannel> channels) {
        this.channels = channels;
    }

    @PostConstruct
    public void validateConfiguration() {
        if (channels == null || channels.isEmpty()) {
            throw new IllegalStateException("No notification service configured! " +
                    "Enable at least one of 'notification.email.enabled' or 'notification.sms.enabled'.");
        }
        logger.info("Loaded Notification Channels: {}", channels.stream()
                .map(c -> c.getClass().getSimpleName()).toList());
    }

    public void notifyAllChannels(String recipient, String message) {
        for (NotificationChannel channel : channels) {
            channel.sendNotification(recipient, message);
        }
    }
}
