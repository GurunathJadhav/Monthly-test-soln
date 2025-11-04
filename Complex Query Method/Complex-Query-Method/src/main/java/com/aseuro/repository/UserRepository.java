package com.aseuro.repository;

import com.aseuro.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    // 1️⃣ Find users by email domain
    List<User> findByEmailEndingWith(String domain);

    // 2️⃣ Find active users registered in last 30 days
    List<User> findByActiveTrueAndRegistrationDateAfter(LocalDate date);

    // 3️⃣ Find users with more than X orders
    @Query("SELECT u FROM User u WHERE SIZE(u.orders) > :orderCount")
    List<User> findUsersWithMoreThanXOrders(int orderCount);

    // 4️⃣ Find users by multiple statuses (IN clause) sorted by registration date
    List<User> findByStatusInOrderByRegistrationDateDesc(List<String> statuses);

    // 5️⃣ Count users by status and registration year
    @Query("SELECT COUNT(u) FROM User u WHERE u.status = :status AND FUNCTION('YEAR', u.registrationDate) = :year")
    long countByStatusAndYear(String status, int year);
}
