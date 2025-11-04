package com.aseuro.service;

import com.aseuro.entity.BankTransferPayment;
import com.aseuro.entity.CreditCardPayment;
import com.aseuro.entity.PayPalPayment;
import com.aseuro.entity.Payment;
import com.aseuro.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void createSamplePayments() {
        repository.save(new CreditCardPayment(new BigDecimal("1200.50"), "SUCCESS", "4111111111111111", "123"));
        repository.save(new PayPalPayment(new BigDecimal("800.00"), "PENDING", "user@example.com"));
        repository.save(new BankTransferPayment(new BigDecimal("5000.00"), "FAILED", "1234567890", "IFSC0001"));
    }

    public List<Payment> getAllPayments() {
        return repository.findAllPayments();
    }

    public List<Payment> getCreditCardPayments() {
        return repository.findAllCreditCardPayments();
    }

    public List<Payment> getPayPalPayments() {
        return repository.findAllPayPalPayments();
    }

    public List<Payment> getBankTransferPayments() {
        return repository.findAllBankTransferPayments();
    }
}
