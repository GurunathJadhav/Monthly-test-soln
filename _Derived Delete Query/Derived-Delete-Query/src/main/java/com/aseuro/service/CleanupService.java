package com.aseuro.service;

import com.aseuro.repository.OrderRepository;
import com.aseuro.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class CleanupService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public CleanupService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public int deleteOldOrders(LocalDateTime cutoffDate) {
        return orderRepository.deleteOldOrders(cutoffDate);
    }

    public int deleteUnverifiedUsers() {
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        return userRepository.deleteUnverifiedOlderThan(sevenDaysAgo);
    }
}
