package com.aseuro.controller;

import com.aseuro.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping("/test/entity-graph")
    public String testEntityGraph() {
        service.printUsingEntityGraph();
        return "Executed using EntityGraph!";
    }

    @GetMapping("/test/join-fetch")
    public String testJoinFetch() {
        service.printUsingJoinFetch();
        return "Executed using Join Fetch!";
    }

    @GetMapping("/test/direct-entity-graph")
    public String testDirectEntityGraph() {
        service.printUsingDirectEntityGraph();
        return "Executed using Direct EntityGraph!";
    }
}
