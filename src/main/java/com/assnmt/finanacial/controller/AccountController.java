package com.assnmt.finanacial.controller;

import com.assnmt.finanacial.dto.request.AccountRequest;
import com.assnmt.finanacial.dto.response.AccountResponse;
import com.assnmt.finanacial.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    @Autowired
    private final AccountService accountService;


    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/createAccount")
    public ResponseEntity<AccountResponse> create(@RequestBody AccountRequest request) {
        AccountResponse acc = accountService.createAccount(request.getAccountName(), request.getCurrency(), request.getBalance());
        return ResponseEntity.status(HttpStatus.CREATED).body(acc);
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccountDetails(@PathVariable String accountId) {
        AccountResponse accountResponse = accountService.getAccount(accountId);
        return ResponseEntity.ok(accountResponse);
    }
}
