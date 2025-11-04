package com.aseuro.repository;

import com.aseuro.entity.OrderEntity;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    @Transactional
    @Modifying
    @Query("DELETE FROM OrderEntity o WHERE o.orderDate < :cutoffDate")
    int deleteOldOrders(LocalDateTime cutoffDate);
}
