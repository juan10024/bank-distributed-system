package com.bank.application.infrastructure.adapter.out.persistence;

import com.bank.application.application.port.out.AccountRepositoryPort;
import com.bank.application.domain.model.Account;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryAccountRepository implements AccountRepositoryPort {
    // Attributes
    private final Map<String, Account> database = new ConcurrentHashMap<>();

    // Constructor
    public InMemoryAccountRepository(){
        database.put("123", new Account("123", "Alice", new BigDecimal("1000.00")));
        database.put("456", new Account("456", "Bob", new BigDecimal("500.00")));
    }

    // Methods

    @Override
    public Optional<Account> findById(String accountId){
        return Optional.ofNullable(database.get(accountId));
    }

    @Override
    public void save(Account account){
        database.put(account.getId(), account); 
    }
}
