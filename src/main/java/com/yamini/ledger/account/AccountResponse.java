package com.yamini.ledger.account;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        UUID customerId,
        String accountNumber,
        String currency,
        BigDecimal balance,
        AccountStatus status,
        LocalDateTime createdAt) {
}