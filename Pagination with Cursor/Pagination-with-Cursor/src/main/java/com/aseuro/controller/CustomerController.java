package com.aseuro.controller;

import com.aseuro.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // Initialize sample data
    @PostMapping("/init")
    public String initData() {
        service.initData();
        return "Customer data initialized successfully!";
    }

    // Cursor-based pagination endpoint
    @GetMapping
    public Map<String, Object> getCustomers(
            @RequestParam(required = false) Long cursor,
            @RequestParam(defaultValue = "3") int limit
    ) {
        return service.getCustomers(cursor, limit);
    }
}
