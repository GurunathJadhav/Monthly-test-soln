package com.aseuro.Dual.DataSource.Configuration.mysql.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private Integer stock;

    public Inventory() {}
    public Inventory(String itemName, Integer stock) {
        this.itemName = itemName;
        this.stock = stock;
    }

    // Getters / Setters
    public Long getId() { return id; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
