package com.aseuro.entity;

import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
public class PayPalPayment extends Payment {

    private String email;

    public PayPalPayment() {}

    public PayPalPayment(BigDecimal amount, String status, String email) {
        super(amount, status);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
