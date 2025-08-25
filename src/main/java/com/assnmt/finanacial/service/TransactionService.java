package com.assnmt.finanacial.service;

import com.assnmt.finanacial.dto.request.TransactionRequest;
import com.assnmt.finanacial.dto.response.TransactionResponse;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public interface TransactionService {
    TransactionResponse performTransaction(String accountId, TransactionRequest req) throws BadRequestException;

    List<TransactionResponse> getTransactions(String accountId, LocalDateTime startDate, LocalDateTime endDate);
}
