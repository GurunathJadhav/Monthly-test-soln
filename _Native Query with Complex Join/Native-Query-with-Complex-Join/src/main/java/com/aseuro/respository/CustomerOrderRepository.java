package com.aseuro.respository;

import com.aseuro.payload.CustomerPurchaseSummary;
import com.aseuro.entity.CustomerOrder;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {

    @Query(value = """
        SELECT 
            c.name AS customerName,
            COUNT(DISTINCT o.id) AS totalOrders,
            SUM(oi.quantity * p.price) AS totalAmount,
            COUNT(DISTINCT cat.id) AS categoriesCount
        FROM customer_table c
        JOIN order_table o ON c.id = o.customer_id
        JOIN order_items oi ON o.id = oi.order_id
        JOIN product_table p ON oi.product_id = p.id
        JOIN categories cat ON p.category_id = cat.id
        WHERE o.order_date >= :startDate
        GROUP BY c.id, c.name
        HAVING COUNT(DISTINCT cat.id) >= 3
           AND SUM(oi.quantity * p.price) > 10000
        ORDER BY totalAmount DESC
        """, nativeQuery = true)
    List<CustomerPurchaseSummary> findHighValueMultiCategoryCustomers(@Param("startDate") LocalDateTime startDate);
}
