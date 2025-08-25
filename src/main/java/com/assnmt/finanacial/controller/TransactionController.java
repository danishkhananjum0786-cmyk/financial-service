package com.assnmt.finanacial.controller;

import com.assnmt.finanacial.dto.request.TransactionRequest;
import com.assnmt.finanacial.dto.response.TransactionResponse;
import com.assnmt.finanacial.service.TransactionService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/transaction")
public class TransactionController {
    @Autowired
    private final TransactionService txService;

    public TransactionController(TransactionService txService) {
        this.txService = txService;
    }


    @PostMapping("/{accountId}/transactions")
    public ResponseEntity<TransactionResponse> saveTransactionDetails(
            @PathVariable String accountId, @RequestBody TransactionRequest req) throws BadRequestException {
        TransactionResponse transactionResponse = txService.performTransaction(accountId, req);
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionResponse);
    }

    @GetMapping("/{accountId}/transactions")
    public ResponseEntity<List<TransactionResponse>> history(
            @PathVariable String accountId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<TransactionResponse> transactionResponseList = txService.getTransactions(accountId, startDate, endDate);
        return ResponseEntity.ok(transactionResponseList);
    }
}
