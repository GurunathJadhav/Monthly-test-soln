package com.aseuro.controller;

import com.aseuro.payload.OrderRequest;
import com.aseuro.validation.groups.BasicInfo;
import com.aseuro.validation.groups.PaymentInfo;
import com.aseuro.validation.groups.ShippingInfo;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {


    @PostMapping("/create")
    public ResponseEntity<String> createOrder(@Validated(BasicInfo.class) @RequestBody OrderRequest orderRequest) {
        return ResponseEntity.ok("Order created successfully with ID: " + orderRequest.getOrderId());
    }


    @PostMapping("/checkout")
    public ResponseEntity<String> checkoutOrder(@Validated(PaymentInfo.class) @RequestBody OrderRequest orderRequest) {
        return ResponseEntity.ok("Payment processed successfully via: " + orderRequest.getPaymentMethod());
    }


    @PostMapping("/ship")
    public ResponseEntity<String> shipOrder(@Validated(ShippingInfo.class) @RequestBody OrderRequest orderRequest) {
        return ResponseEntity.ok("Order shipped to: " + orderRequest.getAddress());
    }

    @PostMapping("/complete")
    public ResponseEntity<String> completeOrder(
            @Validated({BasicInfo.class, PaymentInfo.class, ShippingInfo.class})
            @RequestBody OrderRequest orderRequest) {
        return ResponseEntity.ok("Order completed successfully!");
    }
}
