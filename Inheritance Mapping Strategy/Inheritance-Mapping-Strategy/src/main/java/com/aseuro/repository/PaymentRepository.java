package com.aseuro.repository;

import com.aseuro.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Polymorphic query (works across all subclasses)
    @Query("SELECT p FROM Payment p")
    List<Payment> findAllPayments();

    // Filter by type using TYPE operator
    @Query("SELECT p FROM Payment p WHERE TYPE(p) = CreditCardPayment")
    List<Payment> findAllCreditCardPayments();

    @Query("SELECT p FROM Payment p WHERE TYPE(p) = PayPalPayment")
    List<Payment> findAllPayPalPayments();

    @Query("SELECT p FROM Payment p WHERE TYPE(p) = BankTransferPayment")
    List<Payment> findAllBankTransferPayments();
}
