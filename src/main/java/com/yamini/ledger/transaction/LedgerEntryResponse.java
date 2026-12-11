package com.yamini.ledger.transaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record LedgerEntryResponse(
        UUID id,
        UUID transactionId,
        EntryDirection direction,
        BigDecimal amount,
        LocalDateTime createdAt) {
}