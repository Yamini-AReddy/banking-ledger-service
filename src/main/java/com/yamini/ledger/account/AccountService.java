package com.yamini.ledger.account;

import com.yamini.ledger.common.exception.ResourceNotFoundException;
import com.yamini.ledger.customer.CustomerRepository;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Transactional
    public AccountResponse create(CreateAccountRequest request) {
        if (!customerRepository.existsById(request.customerId())) {
            throw new ResourceNotFoundException("Customer not found: " + request.customerId());
        }
        Account account = new Account();
        account.setCustomerId(request.customerId());
        account.setCurrency(request.currency());
        account.setAccountNumber(generateAccountNumber());
        return toResponse(accountRepository.save(account));
    }

    @Transactional(readOnly = true)
    public AccountResponse get(UUID id) {
        return accountRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
    }

    private String generateAccountNumber() {
        String number;
        do {
            number = String.format("%012d", ThreadLocalRandom.current().nextLong(1_000_000_000_000L));
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }

    private AccountResponse toResponse(Account a) {
        return new AccountResponse(a.getId(), a.getCustomerId(), a.getAccountNumber(),
                a.getCurrency(), a.getBalance(), a.getStatus(), a.getCreatedAt());
    }
}