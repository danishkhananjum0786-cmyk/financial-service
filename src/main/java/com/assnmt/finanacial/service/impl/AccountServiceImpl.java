package com.assnmt.finanacial.service.impl;

import com.assnmt.finanacial.dto.response.AccountResponse;
import com.assnmt.finanacial.entity.AccountEntity;
import com.assnmt.finanacial.exception.BadRequestException;
import com.assnmt.finanacial.exception.ResourceNotFoundException;
import com.assnmt.finanacial.repository.AccountRepository;
import com.assnmt.finanacial.service.AccountService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepo;

    public AccountServiceImpl(AccountRepository accountRepo) {
        this.accountRepo = accountRepo;
    }

    public AccountResponse createAccount(String name, String currency, BigDecimal balance) {
        if (name == null || currency == null) {
            throw new BadRequestException("Name and currency are required");
        }
        if (balance != null && balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("Balance cannot be negative");
        }

        AccountEntity account = new AccountEntity();
        account.setAccountName(name);
        account.setCurrency(currency);
        account.setBalance(balance != null ? balance : BigDecimal.ZERO);
        return this.prepareResponse(accountRepo.save(account));
    }

    private AccountResponse prepareResponse(AccountEntity save) {
        AccountResponse accountResponse = new AccountResponse();
        accountResponse.setAccountId(save.getAccountId());
        accountResponse.setAccountName(save.getAccountName());
        accountResponse.setBalance(save.getBalance());
        accountResponse.setCurrency(save.getCurrency());
        return accountResponse;
    }

    public AccountResponse getAccount(String id) {
        AccountEntity accountEntity = accountRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
        return prepareResponse(accountEntity);

    }
}

