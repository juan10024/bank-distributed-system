package com.bank.application.application.service;

import com.bank.application.application.port.in.DepositUseCase;
import com.bank.application.application.port.in.WithdrawUseCase;
import com.bank.application.application.port.out.AccountRepositoryPort;
import com.bank.application.domain.model.Account;

import java.math.BigDecimal;

public class AccountApplicationService implements DepositUseCase, WithdrawUseCase {
    // Attributes
    private final AccountRepositoryPort accountRepositoryPort;

    // Constructor
    public AccountApplicationService(AccountRepositoryPort accountRepositoryPort){
        this.accountRepositoryPort = accountRepositoryPort;
    }

    // Methods
    @Override
    public Account executeDeposit(String accountId, BigDecimal amount){
        Account account = accountRepositoryPort.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));

        account.deposit(amount);
        accountRepositoryPort.save(account);
        return  account;
    }

    @Override
    public Account executeWithdraw(String accountId, BigDecimal amount){
        Account account = accountRepositoryPort.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));

        account.withdraw(amount);
        accountRepositoryPort.save(account);
        return  account;
    }

}
