package com.lsg.payment.ingestor.controller;

import com.lsg.payment.ingestor.entity.Account;
import com.lsg.payment.ingestor.exception.ResourceNotFoundException;
import com.lsg.payment.ingestor.repository.AccountRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository repository;

    public AccountController(AccountRepository repository) {
        this.repository = repository;
    }
    @GetMapping("/{id}")
    public Account getAccount(@PathVariable String accountId) {
        return repository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountId));
    }
}