package com.aseuro.service;

import com.aseuro.entity.Customer;
import com.aseuro.repository.CustomerRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public void initData() {
        repository.deleteAll();

        List<Customer> customers = List.of(
                new Customer("Yogesh G", "yogesg@gmail.com", "Delhi"),
                new Customer("Kiran Kumar", "kiran@gmail.com", "Mumbai"),
                new Customer("Manoj Kumar", "manoj@gmail.com", "Pune"),
                new Customer("Gurunath Jadhav", "gurunath@gmail.com", "Hyderabad"),
                new Customer("Gagan R", "gagan@gmail.com", "Chennai")

        );

        repository.saveAll(customers);
    }

    public Map<String, Object> getCustomers(Long cursor, int limit) {
        List<Customer> customers;

        if (cursor == null) {
            customers = repository.findFirstPage(PageRequest.of(0, limit));
        } else {
            customers = repository.findNextPage(cursor, PageRequest.of(0, limit));
        }

        // Determine next cursor
        Long nextCursor = customers.isEmpty()
                ? null
                : customers.get(customers.size() - 1).getId();

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("data", customers);
        response.put("nextCursor", nextCursor);

        return response;
    }
}
