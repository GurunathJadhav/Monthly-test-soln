package com.aseuro.controller;

import com.aseuro.entity.*;
import com.aseuro.payload.CustomerPurchaseSummary;

import com.aseuro.respository.CustomerOrderRepository;
import com.aseuro.respository.CustomerReportService;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerOrderController {

    private final CustomerOrderRepository repository;
    private final EntityManager em;

    public CustomerOrderController(CustomerOrderRepository repository, EntityManager em) {
        this.repository = repository;
        this.em = em;
    }

    @PostMapping("/init")
    @Transactional
    public String initData() {
        Category cat1 = new Category("Electronics");
        Category cat2 = new Category("Books");
        Category cat3 = new Category("Clothing");
        Category cat4 = new Category("Home");
        em.persist(cat1); em.persist(cat2); em.persist(cat3); em.persist(cat4);

        Product p1 = new Product("Laptop", 40000.0, cat1);
        Product p2 = new Product("Novel", 800.0, cat2);
        Product p3 = new Product("T-shirt", 500.0, cat3);
        Product p4 = new Product("Lamp", 1200.0, cat4);
        em.persist(p1); em.persist(p2); em.persist(p3); em.persist(p4);

        Customer c1 = new Customer("Alice", true);
        em.persist(c1);

        CustomerOrder o1 = new CustomerOrder(LocalDateTime.now().minusMonths(1), c1);
        em.persist(o1);

        em.persist(new OrderItem(2, o1, p1));
        em.persist(new OrderItem(3, o1, p2));
        em.persist(new OrderItem(4, o1, p3));
        em.persist(new OrderItem(1, o1, p4));

        return "Sample data inserted successfully!";
    }

    @GetMapping("/report")
    public List<CustomerPurchaseSummary> getReport() {
        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);
        return repository.findHighValueMultiCategoryCustomers(sixMonthsAgo);
    }
}

