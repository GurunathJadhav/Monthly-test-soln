package com.aseuro.service;

import com.aseuro.annotation.LogExecutionTime;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @LogExecutionTime
    public String getUserById(Long id) {
        if (id == 0) {
            throw new IllegalArgumentException("User ID cannot be 0");
        }
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return "User-" + id;
    }
}
