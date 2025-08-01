package com.abc.Bank.repository;

import com.abc.Bank.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Find all transactions for a given account ID
    List<Transaction> findByAccountAccountId(Long accountId);

    List<Transaction> findBySenderAccount_AccountIdOrReceiverAccount_AccountId(Long senderId, Long receiverId);

    // Find transactions for an account within a date range
    List<Transaction> findByAccountAccountIdAndTimestampBetween(Long accountId, LocalDateTime startDate, LocalDateTime endDate);



}
