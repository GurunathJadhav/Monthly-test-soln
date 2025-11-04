package com.aseuro.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/test")
public class TestController {

    private static final Logger logger = LoggerFactory.getLogger(TestController.class);

    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "World") String name) throws InterruptedException {
        logger.info("Processing request in controller...");
        // Simulate delay
        TimeUnit.MILLISECONDS.sleep(500);
        logger.info("Processing done for name={}", name);
        return "Hello, " + name + "!";
    }
}
