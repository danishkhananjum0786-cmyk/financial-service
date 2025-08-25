package com.assnmt.finanacial.dto.request;

import com.assnmt.finanacial.util.TransactionType;
import lombok.Data;

import java.math.BigDecimal;

@Data

public class TransactionRequest {

    private TransactionType type;
    private BigDecimal amount;
    private String description;

    public TransactionRequest() {
    }

    public TransactionRequest(TransactionType type, BigDecimal amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
