package com.assnmt.finanacial.service;

import com.assnmt.finanacial.dto.response.AccountResponse;
import com.assnmt.finanacial.entity.AccountEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public interface AccountService {
    AccountResponse createAccount(String accountName, String currency, BigDecimal balance);

    AccountResponse getAccount(String accountId);
}
