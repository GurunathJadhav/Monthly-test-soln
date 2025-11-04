package com.aseuro.Dual.DataSource.Configuration.service;

import com.aseuro.Dual.DataSource.Configuration.mysql.entity.Inventory;
import com.aseuro.Dual.DataSource.Configuration.mysql.repository.InventoryRepository;
import com.aseuro.Dual.DataSource.Configuration.postgres.entity.Customer;
import com.aseuro.Dual.DataSource.Configuration.postgres.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DataService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Transactional("postgresTransactionManager")
    public Customer createCustomer(String name, String email) {
        return customerRepository.save(new Customer(null, name, email));
    }

    @Transactional(readOnly = true, transactionManager = "mysqlTransactionManager")
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
}
