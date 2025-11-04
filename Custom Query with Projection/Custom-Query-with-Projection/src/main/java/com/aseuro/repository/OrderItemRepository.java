package com.aseuro.repository;

import com.aseuro.payload.ProductSalesDTO;

import com.aseuro.entity.OrderItem;
import com.aseuro.payload.ProductSalesView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // ✅ Class-based projection
    @Query("""
        SELECT new com.aseuro.payload.ProductSalesDTO(
            p.name,
            c.name,
            SUM(oi.quantity),
            SUM(oi.quantity * p.price)
        )
        FROM OrderItem oi
        JOIN oi.product p
        JOIN p.category c
        JOIN oi.order o
        WHERE o.orderDate >= :startDate
        GROUP BY p.name, c.name
        ORDER BY SUM(oi.quantity * p.price) DESC
    """)
    List<ProductSalesDTO> findProductSalesDTO(@Param("startDate") LocalDateTime startDate);

    // ✅ Interface-based projection
    @Query("""
        SELECT 
            p.name AS productName,
            c.name AS categoryName,
            SUM(oi.quantity) AS totalQuantity,
            SUM(oi.quantity * p.price) AS totalRevenue
        FROM OrderItem oi
        JOIN oi.product p
        JOIN p.category c
        JOIN oi.order o
        WHERE o.orderDate >= :startDate
        GROUP BY p.name, c.name
        ORDER BY SUM(oi.quantity * p.price) DESC
    """)
    List<ProductSalesView> findProductSalesProjection(@Param("startDate") LocalDateTime startDate);
}
