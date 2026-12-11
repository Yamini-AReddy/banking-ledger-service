package com.yamini.ledger.transaction;

import com.yamini.ledger.account.AccountRepository;
import com.yamini.ledger.common.PageResponse;
import com.yamini.ledger.common.exception.ResourceNotFoundException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransactionHistoryService {

    private final AccountRepository accountRepository;
    private final LedgerEntryRepository ledgerEntryRepository;

    @Transactional(readOnly = true)
    public PageResponse<LedgerEntryResponse> getHistory(UUID accountId, Pageable pageable) {
        if (!accountRepository.existsById(accountId)) {
            throw new ResourceNotFoundException("Account not found: " + accountId);
        }
        return PageResponse.from(
                ledgerEntryRepository.findByAccountId(accountId, pageable)
                        .map(e -> new LedgerEntryResponse(
                                e.getId(), e.getTransactionId(), e.getDirection(),
                                e.getAmount(), e.getCreatedAt())));
    }
}