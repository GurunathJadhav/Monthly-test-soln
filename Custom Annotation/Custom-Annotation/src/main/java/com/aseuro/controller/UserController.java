package com.aseuro.controller;

import com.aseuro.annotation.LogExecutionTime;
import com.aseuro.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @LogExecutionTime
    public String getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
