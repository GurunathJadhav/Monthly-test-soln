package com.aseuro.Dual.DataSource.Configuration.mysql.repository;


import com.aseuro.Dual.DataSource.Configuration.mysql.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {}
