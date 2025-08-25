package com.assnmt.finanacial.controller;

import com.assnmt.finanacial.dto.request.TransactionRequest;
import com.assnmt.finanacial.entity.AccountEntity;
import com.assnmt.finanacial.repository.AccountRepository;
import com.assnmt.finanacial.util.TransactionType;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigDecimal;
import java.util.UUID;

import static com.sun.org.apache.xerces.internal.util.PropertyState.is;
import static org.springframework.http.RequestEntity.get;
import static org.springframework.http.RequestEntity.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@WebMvcTest
public class TransactionControllerIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountRepository accountRepo;

    private AccountEntity account;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        accountRepo.deleteAll();

        account = new AccountEntity();
        account.setAccountId(UUID.randomUUID().toString());
        account.setAccountName("Checking");
        account.setCurrency("USD");
        account.setBalance(BigDecimal.valueOf(1000));
        accountRepo.save(account);
    }



    @Test
    @SneakyThrows
    void testCreditTransaction() throws Exception {
        TransactionRequest request = new TransactionRequest(TransactionType.CREDIT, new BigDecimal("200.00"), "Salary");

        mockMvc.perform(post("/api/v1/accounts/{accountId}/transactions", account.getAccountId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amount", is(200.00)))
                .andExpect(jsonPath("$.type", is("CREDIT")))
                .andExpect(jsonPath("$.description", is("Salary")))
                .andExpect(jsonPath("$.accountId", is(account.getAccountId())));
    }

    @Test
    void testDebitInsufficientBalanceEndpoint() throws Exception {
        String json = """
            { "type":"DEBIT", "amount":2000 }
        """;

        mockMvc.perform(post("/api/v1/accounts/" + account.getAccountId() + "/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Insufficient balance"));
    }

    @Test
    void testGetTransactionsEndpoint() throws Exception {
        mockMvc.perform((RequestBuilder) get("/api/v1/accounts/" + account.getAccountId() + "/transactions"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }
}
