package com.aseuro.service;

import com.aseuro.repository.OrderRepository;
import org.springframework.stereotype.Service;

import com.aseuro.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }


    @Transactional(readOnly = true)
    public void printUsingEntityGraph() {
        repository.findAll().forEach(order -> {
            System.out.println("Customer: " + order.getCustomer().getName());
            order.getOrderItems().forEach(item ->
                    System.out.println("Product: " + item.getProduct().getName()));
        });
    }


    @Transactional(readOnly = true)
    public void printUsingJoinFetch() {
        repository.findAllWithJoinFetch().forEach(order -> {
            System.out.println("Customer: " + order.getCustomer().getName());
            order.getOrderItems().forEach(item ->
                    System.out.println("Product: " + item.getProduct().getName()));
        });
    }


    @Transactional(readOnly = true)
    public void printUsingDirectEntityGraph() {
        repository.findAllWithDirectEntityGraph().forEach(order -> {
            System.out.println("Customer: " + order.getCustomer().getName());
            order.getOrderItems().forEach(item ->
                    System.out.println("Product: " + item.getProduct().getName()));
        });
    }
}
