package com.yamini.ledger.customer;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerResponse(UUID id, String name, String email, LocalDateTime createdAt) {
}