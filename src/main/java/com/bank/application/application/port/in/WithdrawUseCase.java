package com.bank.application.application.port.in;

import com.bank.application.domain.model.Account;

import java.math.BigDecimal;

public interface WithdrawUseCase {
    Account executeWithdraw(String accountId, BigDecimal amount);
}
