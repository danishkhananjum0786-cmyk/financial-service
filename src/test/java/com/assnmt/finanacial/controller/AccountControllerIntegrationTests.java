package com.assnmt.finanacial.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.http.RequestEntity.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.http.RequestEntity.get;

@SpringBootTest
@AutoConfigureMockMvc
public class AccountControllerIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testCreateAccountEndpoint() throws Exception {
        String json = """
            { "accountName":"Savings", "currency":"USD", "balance":100 }
        """;

        mockMvc.perform(post("/api/v1/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountId").exists())
                .andExpect(jsonPath("$.accountName").value("Savings"));
    }

    @Test
    void testGetAccountNotFoundEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/accounts/nonexistent"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Account not found: nonexistent"));
    }

}
