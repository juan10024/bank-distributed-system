package com.bank.application.infrastructure.adapter.in.web;

import com.bank.application.application.port.in.DepositUseCase;
import com.bank.application.application.port.in.WithdrawUseCase;
import com.bank.application.domain.model.Account;
import com.bank.application.infrastructure.adapter.in.web.dto.ApiResponse;
import com.bank.application.infrastructure.adapter.in.web.dto.TransactionRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    // Attributes
    private final DepositUseCase depositUseCase;
    private final WithdrawUseCase withdrawUseCase;

    // Constructor
    public AccountController(DepositUseCase depositUseCase, WithdrawUseCase withdrawUseCase){
        this.depositUseCase = depositUseCase;
        this.withdrawUseCase = withdrawUseCase;
    }

    // Methods
    @PostMapping("/{id}/deposits")
    public ResponseEntity<ApiResponse<Account>> deposit(@PathVariable String id, @RequestBody TransactionRequest request){
        Account updatedAccount = depositUseCase.executeDeposit(id, request.amount());
        return ResponseEntity.ok(ApiResponse.success("Deposit successfully completed", updatedAccount));
    }

    @PostMapping("/{id}/withdrawals")
    public ResponseEntity<ApiResponse<Account>> withdraw(@PathVariable String id, @RequestBody TransactionRequest request){
        Account updatedAccount = withdrawUseCase.executeWithdraw(id, request.amount());
        return ResponseEntity.ok(ApiResponse.success("Withdraw successfully completed", updatedAccount));
    }
}

