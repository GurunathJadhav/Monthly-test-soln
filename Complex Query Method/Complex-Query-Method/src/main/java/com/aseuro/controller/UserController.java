package com.aseuro.controller;

import com.aseuro.entity.User;
import com.aseuro.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/domain")
    public List<User> getUsersByDomain(@RequestParam String domain) {
        return userService.getUsersByEmailDomain(domain);
    }

    @GetMapping("/active")
    public List<User> getActiveUsersLast30Days() {
        return userService.getActiveUsersLast30Days();
    }

    @GetMapping("/orders/{count}")
    public List<User> getUsersWithMoreThanOrders(@PathVariable int count) {
        return userService.getUsersWithMoreThanXOrders(count);
    }

    @GetMapping("/statuses")
    public List<User> getUsersByStatuses(@RequestParam List<String> statuses) {
        return userService.getUsersByStatuses(statuses);
    }

    @GetMapping("/count")
    public long countUsersByStatusAndYear(@RequestParam String status, @RequestParam int year) {
        return userService.countUsersByStatusAndYear(status, year);
    }

    @PostMapping("/init")
    public String initUsers() {
        List<User> users = List.of(
                new User("Alice", "alice@gmail.com", true, LocalDate.now().minusDays(10), "ACTIVE"),
                new User("Bob", "bob@yahoo.com", false, LocalDate.now().minusDays(50), "INACTIVE"),
                new User("Charlie", "charlie@gmail.com", true, LocalDate.now().minusDays(5), "ACTIVE"),
                new User("David", "david@outlook.com", true, LocalDate.now().minusDays(60), "SUSPENDED")
        );
        userService.saveAll(users);
        return "Sample users created!";
    }

}
