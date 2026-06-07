package com.bank.application.domain.exception;

public class InsufficientFundsException extends  RuntimeException {
    public InsufficientFundsException(String message){
        super(message);
    }
}
