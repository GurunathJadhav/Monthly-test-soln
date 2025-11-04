package com.aseuro.controller;

import com.aseuro.entity.Payment;
import com.aseuro.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/init")
    public String createSamplePayments() {
        service.createSamplePayments();
        return "Sample payments created!";
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return service.getAllPayments();
    }

    @GetMapping("/creditcard")
    public List<Payment> getCreditCardPayments() {
        return service.getCreditCardPayments();
    }

    @GetMapping("/paypal")
    public List<Payment> getPayPalPayments() {
        return service.getPayPalPayments();
    }

    @GetMapping("/bank")
    public List<Payment> getBankTransferPayments() {
        return service.getBankTransferPayments();
    }
}
