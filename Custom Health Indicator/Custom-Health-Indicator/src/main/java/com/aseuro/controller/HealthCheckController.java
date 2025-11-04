package com.aseuro.controller;

import com.aseuro.health.ExternalApiHealthIndicator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthComponent;
import org.springframework.boot.actuate.health.HealthEndpoint;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthCheckController {

    private final ExternalApiHealthIndicator indicator;

    public HealthCheckController(ExternalApiHealthIndicator indicator) {
        this.indicator = indicator;
    }

    @GetMapping("/external")
    public Health getExternalHealth() {
        return indicator.health();
    }
}
