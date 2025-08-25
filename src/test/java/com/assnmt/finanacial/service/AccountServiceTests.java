package com.assnmt.finanacial.service;

import com.assnmt.finanacial.dto.response.AccountResponse;
import com.assnmt.finanacial.exception.BadRequestException;
import com.assnmt.finanacial.exception.ResourceNotFoundException;
import com.assnmt.finanacial.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AccountServiceTests {
    @Autowired
    private AccountService accountService;

    @Autowired
    private AccountRepository accountRepo;

    @Test
    void testCreateAccountSuccess() {
        AccountResponse acc = accountService.createAccount("Savings", "USD", BigDecimal.valueOf(500));
        assertNotNull(acc.getAccountId());
        assertEquals("Savings", acc.getAccountName());
        assertEquals(BigDecimal.valueOf(500), acc.getBalance());
    }

    @Test
    void testCreateAccountWithoutName() {
        assertThrows(BadRequestException.class,
                () -> accountService.createAccount(null, "USD", BigDecimal.TEN));
    }

    @Test
    void testCreateAccountWithNegativeBalance() {
        assertThrows(BadRequestException.class,
                () -> accountService.createAccount("Savings", "USD", BigDecimal.valueOf(-10)));
    }

    @Test
    void testGetAccountNotFound() {
        assertThrows(ResourceNotFoundException.class,
                () -> accountService.getAccount("non-existing-id"));
    }
}
