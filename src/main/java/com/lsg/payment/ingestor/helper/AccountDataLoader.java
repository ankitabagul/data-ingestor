package com.lsg.payment.ingestor.helper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lsg.payment.ingestor.entity.Account;
import com.lsg.payment.ingestor.repository.AccountRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class AccountDataLoader {

    private final AccountRepository repository;
    private final ObjectMapper objectMapper; // ✅ Injected

    public AccountDataLoader(AccountRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    public void loadAccounts() {
        try {
            // ✅ Avoid duplicate load on restart
            if (repository.count() > 0) {
                System.out.println("ℹ️ Accounts already loaded, skipping...");
                return;
            }

            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("accounts.json");

            // ✅ Safety check
            if (inputStream == null) {
                throw new RuntimeException("accounts.json not found in resources");
            }

            List<Account> accounts = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Account>>() {}
            );

            repository.saveAll(accounts);

            System.out.println("✅ Accounts loaded: " + accounts.size());

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load accounts.json", e);
        }
    }
}