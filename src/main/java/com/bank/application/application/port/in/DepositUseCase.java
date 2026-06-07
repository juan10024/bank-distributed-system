package com.bank.application.application.port.in;

import com.bank.application.domain.model.Account;

import java.math.BigDecimal;

public interface DepositUseCase {
    Account executeDeposit(String accountId, BigDecimal amount);
}
