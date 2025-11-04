package com.aseuro.payload;

import com.aseuro.validation.ValidPhoneNumber;
import jakarta.validation.constraints.NotBlank;

public class CustomerRequest {

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @ValidPhoneNumber
    private String phoneNumber;

    public CustomerRequest() {}

    public CustomerRequest(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
