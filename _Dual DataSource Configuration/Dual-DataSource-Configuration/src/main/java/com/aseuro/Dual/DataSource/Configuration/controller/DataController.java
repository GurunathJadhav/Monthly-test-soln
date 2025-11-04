package com.aseuro.Dual.DataSource.Configuration.controller;

import com.aseuro.Dual.DataSource.Configuration.postgres.entity.Customer;
import com.aseuro.Dual.DataSource.Configuration.mysql.entity.Inventory;
import com.aseuro.Dual.DataSource.Configuration.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/data")
public class DataController {

    @Autowired
    private DataService dataService;

    @PostMapping("/customer")
    public Customer createCustomer(@RequestParam String name, @RequestParam String email) {
        return dataService.createCustomer(name, email);
    }

    @GetMapping("/inventory")
    public List<Inventory> getInventory() {
        return dataService.getAllInventory();
    }
}
