package com.aseuro.service;

import com.aseuro.entity.Account;
import com.aseuro.exception.InsufficientBalanceException;
import com.aseuro.repository.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private static final Logger log = LoggerFactory.getLogger(AccountService.class);
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(Account account) {
        try {
            Account saved = accountRepository.save(account);
            log.info("✅ Account created for owner: {}", saved.getOwner());
            return saved;
        } catch (DataAccessException ex) {
            log.error("Database error during account creation: {}", ex.getMessage(), ex);
            throw ex;
        }
    }

    public void withdraw(Long accountId, Double amount) throws InsufficientBalanceException {
        try {
            Account account = accountRepository.findAccountByIdOrThrow(accountId);
            if (account.getBalance() < amount) {
                throw new InsufficientBalanceException("Insufficient balance for account: " + account.getOwner());
            }
            account.setBalance(account.getBalance() - amount);
            accountRepository.save(account);
            log.info("Withdrawal of {} successful for account {}", amount, accountId);
        } catch (DataAccessException ex) {
            log.error("Database error during withdrawal for account {}: {}", accountId, ex.getMessage(), ex);
            throw ex;
        }
    }

    public void deposit(Long accountId, Double amount) {
        try {
            Account account = accountRepository.findAccountByIdOrThrow(accountId);
            account.setBalance(account.getBalance() + amount);
            accountRepository.save(account);
            log.info("Deposit of {} successful for account {}", amount, accountId);
        } catch (DataAccessException ex) {
            log.error("Database error during deposit for account {}: {}", accountId, ex.getMessage(), ex);
            throw ex;
        }
    }
}
