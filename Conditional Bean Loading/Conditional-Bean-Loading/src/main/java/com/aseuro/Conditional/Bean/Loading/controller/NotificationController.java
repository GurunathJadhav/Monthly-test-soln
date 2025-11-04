package com.aseuro.Conditional.Bean.Loading.controller;

import com.aseuro.Conditional.Bean.Loading.service.NotificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notify")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public String sendNotification(@RequestParam String recipient, @RequestParam String message) {
        notificationService.notifyAllChannels(recipient, message);
        return "Notification sent successfully!";
    }
}
