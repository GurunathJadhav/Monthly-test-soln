package com.aseuro.Dual.DataSource.Configuration.postgres.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    public Customer() {}
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Customer(Object o, String name, String email) {
    }

    // Getters / Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
