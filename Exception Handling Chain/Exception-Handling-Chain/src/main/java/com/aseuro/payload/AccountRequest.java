package com.aseuro.payload;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class AccountRequest {

    @NotBlank(message = "Owner name cannot be blank")
    private String owner;

    @Min(value = 0, message = "Initial balance must be >= 0")
    private Double balance;

    public AccountRequest() {}

    public AccountRequest(String owner, Double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // Getters and Setters
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
}
