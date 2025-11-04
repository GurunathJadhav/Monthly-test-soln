package com.aseuro.payload;

import com.aseuro.validation.groups.BasicInfo;
import com.aseuro.validation.groups.PaymentInfo;
import com.aseuro.validation.groups.ShippingInfo;
import jakarta.validation.constraints.*;

public class OrderRequest {


    @NotNull(groups = BasicInfo.class, message = "Order ID is required")
    private Long orderId;

    @NotNull(groups = BasicInfo.class, message = "Customer ID is required")
    private Long customerId;

    @NotBlank(groups = PaymentInfo.class, message = "Payment method is required")
    private String paymentMethod;

    @NotNull(groups = PaymentInfo.class, message = "Amount cannot be null")
    @DecimalMin(value = "0.1", groups = PaymentInfo.class, message = "Amount must be greater than zero")
    private Double amount;


    @NotBlank(groups = ShippingInfo.class, message = "Address cannot be blank")
    private String address;

    @NotBlank(groups = ShippingInfo.class, message = "City cannot be blank")
    private String city;

    @NotBlank(groups = ShippingInfo.class, message = "Pincode cannot be blank")
    @Pattern(groups = ShippingInfo.class, regexp = "\\d{6}", message = "Pincode must be 6 digits")
    private String pincode;


    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
}
