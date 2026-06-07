package com.bank.application.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;

public record TransactionRequest(BigDecimal amount) { }
