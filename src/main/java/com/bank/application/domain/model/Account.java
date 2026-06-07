package com.bank.application.domain.model;

import com.bank.application.domain.exception.InsufficientFundsException;

import java.math.BigDecimal;

public class Account {
    // Attributes
    private final String id;
    private final String holderName;
    private BigDecimal balance;

    // Constructor
    public Account(String id, String holderName, BigDecimal balance){
        this.id = id;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Methods
    public String getId(){ return id; };
    public String getHolderName(){ return holderName; };
    public BigDecimal getBalance(){ return balance; };

    public void deposit(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw  new IllegalArgumentException("The amount must be more that zero and not null");
        }

        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw  new IllegalArgumentException("The amount must be more that zero and not null");
        }
        else if (this.balance.compareTo(amount) < 0) {
            throw  new InsufficientFundsException("Insufficient balance, please, try again");
        }

        this.balance = this.balance.subtract(amount);
    }
}
