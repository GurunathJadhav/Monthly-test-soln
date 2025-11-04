package com.aseuro.repository;


import com.aseuro.entity.Order;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // 1️⃣ Correct version — must extend findAll(), not a new name
    @Override
    @EntityGraph(value = "order-with-customer-items-product", type = EntityGraph.EntityGraphType.FETCH)
    List<Order> findAll();

    // 2️⃣ JPQL with JOIN FETCH (optional alternative)
    @Query("""
        SELECT DISTINCT o FROM Order o
        JOIN FETCH o.customer
        JOIN FETCH o.orderItems oi
        JOIN FETCH oi.product
        """)
    List<Order> findAllWithJoinFetch();

    // 3️⃣ Simpler EntityGraph inline version
    @EntityGraph(attributePaths = {"customer", "orderItems.product"})
    @Query("SELECT o FROM Order o")
    List<Order> findAllWithDirectEntityGraph();
}
