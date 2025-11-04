package com.aseuro.Dual.DataSource.Configuration.postgres.repository;

import com.aseuro.Dual.DataSource.Configuration.postgres.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}
