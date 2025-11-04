package com.aseuro.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "orders")
@NamedEntityGraph(
        name = "order-with-customer-items-product",
        attributeNodes = {
                @NamedAttributeNode("customer"),
                @NamedAttributeNode(value = "orderItems", subgraph = "items-subgraph")
        },
        subgraphs = {
                @NamedSubgraph(
                        name = "items-subgraph",
                        attributeNodes = {
                                @NamedAttributeNode("product")
                        }
                )
        }
)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Customer customer;

    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    private List<OrderItem> orderItems;

    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<OrderItem> getOrderItems() { return orderItems; }
}
