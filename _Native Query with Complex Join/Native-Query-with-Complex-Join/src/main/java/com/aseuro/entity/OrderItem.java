package com.aseuro.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id") // ✅ references 'orders.id'
    private CustomerOrder order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id") // ✅ references 'product_table.id'
    private Product product;

    public OrderItem(int i, CustomerOrder o1, Product p1) {
    }

    // Constructors, getters, setters...
}
