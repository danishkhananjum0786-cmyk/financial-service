package com.assnmt.finanacial.service.impl;

import com.assnmt.finanacial.dto.request.TransactionRequest;
import com.assnmt.finanacial.dto.response.TransactionResponse;
import com.assnmt.finanacial.entity.AccountEntity;
import com.assnmt.finanacial.entity.TransactionEntity;
import com.assnmt.finanacial.exception.BadRequestException;
import com.assnmt.finanacial.exception.ResourceNotFoundException;
import com.assnmt.finanacial.repository.AccountRepository;
import com.assnmt.finanacial.repository.TransactionRepository;
import com.assnmt.finanacial.service.TransactionService;
import com.assnmt.finanacial.util.TransactionType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {
    @Autowired
    private final AccountRepository accountRepo;

    @Autowired
    private final TransactionRepository txRepo;

    public TransactionServiceImpl(AccountRepository accountRepo, TransactionRepository txRepo) {
        this.accountRepo = accountRepo;
        this.txRepo = txRepo;
    }

    @Transactional
    public TransactionResponse performTransaction(String accountId, TransactionRequest request) {
        AccountEntity account = accountRepo.findById(accountId).orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountId));

        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0)
            throw new BadRequestException("Amount must be positive");

        if (request.getType() == TransactionType.DEBIT) {
            if (account.getBalance().compareTo(request.getAmount()) < 0)
                throw new BadRequestException("Insufficient balance");
            account.setBalance(account.getBalance().subtract(request.getAmount()));
        } else {
            account.setBalance(account.getBalance().add(request.getAmount()));
        }

        account.setUpdatedAt(LocalDateTime.now());
        try {
            accountRepo.save(account);
        } catch (OptimisticLockingFailureException e) {
            throw e;
        }
        TransactionEntity tx = new TransactionEntity();
        tx.setAccount(account);
        tx.setType(request.getType());
        tx.setAmount(request.getAmount());
        tx.setDescription(request.getDescription());

        TransactionEntity transactionEntity = txRepo.save(tx);
        return prepareResponse(transactionEntity);
    }

    private TransactionResponse prepareResponse(TransactionEntity save) {
        TransactionResponse transactionResponse = new TransactionResponse();
        transactionResponse.setDescription(save.getDescription());
        transactionResponse.setTransactionId(save.getTransactionId());
        transactionResponse.setType(save.getType());
        transactionResponse.setAmount(save.getAmount());
        transactionResponse.setTimestamp(save.getTimestamp());
        transactionResponse.setAccountId(save.getAccount().getAccountId());
        transactionResponse.setUpdatedBalance(save.getAccount().getBalance());

        return transactionResponse;
    }

    @Override
    public List<TransactionResponse> getTransactions(String accountId, LocalDateTime start, LocalDateTime end) {
        /*return txRepo.findByAccountIdAndTimestampBetween(accountId,
                start != null ? start : LocalDateTime.MIN,
                end != null ? end : LocalDateTime.MAX);*/
        return null;
    }
}

