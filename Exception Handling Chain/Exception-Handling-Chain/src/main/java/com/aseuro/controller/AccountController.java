package com.aseuro.controller;

import com.aseuro.entity.Account;
import com.aseuro.exception.InsufficientBalanceException;
import com.aseuro.payload.AccountRequest;
import com.aseuro.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // ✅ Create Account
    @PostMapping
    public ResponseEntity<String> createAccount(@Valid @RequestBody AccountRequest request) {
        Account account = new Account(request.getOwner(), request.getBalance());
        Account saved = accountService.createAccount(account);
        return ResponseEntity.ok("Account created successfully for: " + saved.getOwner() +
                " (ID: " + saved.getId() + ")");
    }

    // ✅ Deposit
    @PostMapping("/{id}/deposit")
    public ResponseEntity<String> deposit(
            @PathVariable Long id,
            @RequestParam Double amount) {
        accountService.deposit(id, amount);
        return ResponseEntity.ok("💰 Deposit successful for account ID: " + id);
    }

    // ✅ Withdraw
    @PostMapping("/{id}/withdraw")
    public ResponseEntity<String> withdraw(
            @PathVariable Long id,
            @RequestParam Double amount) throws InsufficientBalanceException {
        accountService.withdraw(id, amount);
        return ResponseEntity.ok("✅ Withdrawal successful for account ID: " + id);
    }
}
