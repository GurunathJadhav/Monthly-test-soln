package com.aseuro.service;

import com.aseuro.entity.Account;
import com.aseuro.exception.InsufficientBalanceException;
import com.aseuro.repository.AccountRepository;
import jakarta.persistence.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final EntityManager entityManager;

    public AccountService(AccountRepository accountRepository, EntityManager entityManager) {
        this.accountRepository = accountRepository;
        this.entityManager = entityManager;
    }

    @Transactional
    public void transferFunds(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        try {
            // Lock both accounts (order by ID to avoid deadlocks)
            Account fromAccount = accountRepository.findByIdForUpdate(fromAccountId)
                    .orElseThrow(() -> new IllegalArgumentException("From Account not found"));
            Account toAccount = accountRepository.findByIdForUpdate(toAccountId)
                    .orElseThrow(() -> new IllegalArgumentException("To Account not found"));

            if (fromAccount.getBalance().compareTo(amount) < 0) {
                throw new InsufficientBalanceException("Insufficient balance in account " + fromAccountId);
            }

            // Deduct and add
            fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
            toAccount.setBalance(toAccount.getBalance().add(amount));

            accountRepository.save(fromAccount);
            accountRepository.save(toAccount);

        } catch (PessimisticLockException | LockTimeoutException e) {
            throw new LockTimeoutException("Lock timeout while transferring funds");
        }
    }
}
