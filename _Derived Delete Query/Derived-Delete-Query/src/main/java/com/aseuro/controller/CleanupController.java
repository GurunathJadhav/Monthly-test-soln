package com.aseuro.controller;

import com.aseuro.service.CleanupService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/cleanup")
public class CleanupController {

    private final CleanupService cleanupService;

    public CleanupController(CleanupService cleanupService) {
        this.cleanupService = cleanupService;
    }

    @DeleteMapping("/orders")
    public Map<String, Object> deleteOldOrders(@RequestParam("days") int days) {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        int deleted = cleanupService.deleteOldOrders(cutoff);
        return Map.of("deletedOrders", deleted, "cutoffDate", cutoff.toString());
    }

    @DeleteMapping("/unverified-users")
    public Map<String, Object> deleteUnverifiedUsers() {
        int deleted = cleanupService.deleteUnverifiedUsers();
        return Map.of("deletedUsers", deleted, "olderThanDays", 7);
    }
}
