package com.assnmt.finanacial.repository;

import com.assnmt.finanacial.dto.response.TransactionResponse;
import com.assnmt.finanacial.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, String> {

    List<TransactionEntity> findByAccountAccountId(String accountId);

    // With date range filter
    List<TransactionEntity> findByAccountIdAndTimestampBetween(String accountId, LocalDateTime startDate, LocalDateTime endDate);
}
