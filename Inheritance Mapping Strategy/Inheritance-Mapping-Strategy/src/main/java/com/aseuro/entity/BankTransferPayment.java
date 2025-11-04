package com.aseuro.entity;

import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
public class BankTransferPayment extends Payment {

    private String accountNumber;
    private String ifscCode;

    public BankTransferPayment() {}

    public BankTransferPayment(BigDecimal amount, String status, String accountNumber, String ifscCode) {
        super(amount, status);
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }
}
