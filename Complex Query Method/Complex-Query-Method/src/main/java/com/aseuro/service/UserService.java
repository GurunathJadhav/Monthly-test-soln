package com.aseuro.service;

import com.aseuro.entity.User;
import com.aseuro.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsersByEmailDomain(String domain) {
        return userRepository.findByEmailEndingWith(domain);
    }

    public List<User> getActiveUsersLast30Days() {
        LocalDate thirtyDaysAgo = LocalDate.now().minusDays(30);
        return userRepository.findByActiveTrueAndRegistrationDateAfter(thirtyDaysAgo);
    }

    public List<User> getUsersWithMoreThanXOrders(int orderCount) {
        return userRepository.findUsersWithMoreThanXOrders(orderCount);
    }

    public List<User> getUsersByStatuses(List<String> statuses) {
        return userRepository.findByStatusInOrderByRegistrationDateDesc(statuses);
    }

    public long countUsersByStatusAndYear(String status, int year) {
        return userRepository.countByStatusAndYear(status, year);
    }

    // for testing
    public void saveAll(List<User> users) {
        userRepository.saveAll(users);
    }
}
