package com.bank.application.application.port.out;

import com.bank.application.domain.model.Account;

import java.util.Optional;

public interface AccountRepositoryPort {
    Optional<Account> findById(String accountId);
    void save(Account account);
}
