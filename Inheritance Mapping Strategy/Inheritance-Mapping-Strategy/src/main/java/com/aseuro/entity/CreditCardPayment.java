package com.aseuro.entity;

import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
public class CreditCardPayment extends Payment {

    private String cardNumber;
    private String cvv;

    public CreditCardPayment() {}

    public CreditCardPayment(BigDecimal amount, String status, String cardNumber, String cvv) {
        super(amount, status);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCvv() {
        return cvv;
    }
}
