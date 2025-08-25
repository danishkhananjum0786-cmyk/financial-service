package com.assnmt.finanacial.service;

import com.assnmt.finanacial.dto.request.AccountRequest;
import com.assnmt.finanacial.dto.request.TransactionRequest;
import com.assnmt.finanacial.dto.response.TransactionResponse;
import com.assnmt.finanacial.entity.AccountEntity;
import com.assnmt.finanacial.entity.TransactionEntity;
import com.assnmt.finanacial.exception.BadRequestException;
import com.assnmt.finanacial.repository.AccountRepository;
import com.assnmt.finanacial.util.TransactionType;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class TransactionServiceTests {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionService txService;

    private AccountEntity testAccount;

    @BeforeEach
    void setup() {
        testAccount = new AccountEntity();
        testAccount.setAccountName("Checking");
        testAccount.setCurrency("USD");
        testAccount.setBalance(BigDecimal.valueOf(1000));
        accountRepo.save(testAccount);
    }

    @Test
    @SneakyThrows
    void testCreditTransaction() {
        TransactionRequest req = new TransactionRequest();
        req.setType(TransactionType.CREDIT);
        req.setAmount(BigDecimal.valueOf(500));

        TransactionResponse tx = txService.performTransaction(testAccount.getAccountId(), req);
        assertEquals(BigDecimal.valueOf(1500), tx.getAmount());
    }

    @Test
    @SneakyThrows
    void testDebitTransactionSuccess() {
        TransactionRequest req = new TransactionRequest();
        req.setType(TransactionType.DEBIT);
        req.setAmount(BigDecimal.valueOf(200));

        TransactionResponse tx = txService.performTransaction(testAccount.getAccountId(), req);
        assertEquals(BigDecimal.valueOf(800), tx.getAmount());
    }

    @Test
    void testDebitTransactionInsufficientBalance() {
        TransactionRequest req = new TransactionRequest();
        req.setType(TransactionType.DEBIT);
        req.setAmount(BigDecimal.valueOf(2000));

        assertThrows(BadRequestException.class,
                () -> txService.performTransaction(testAccount.getAccountId(), req));
    }

    @Test
    void testTransactionWithInvalidAmount() {
        TransactionRequest req = new TransactionRequest();
        req.setType(TransactionType.CREDIT);
        req.setAmount(BigDecimal.ZERO);

        assertThrows(BadRequestException.class,
                () -> txService.performTransaction(testAccount.getAccountId(), req));
    }

}
