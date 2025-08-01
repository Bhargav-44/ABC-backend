package com.abc.Bank.service;

import com.abc.Bank.entity.Transaction;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface TransactionService {

    // POST /api/transactions — Perform a transaction (Customer)
    ResponseEntity<?> performTransaction(Transaction transaction);

    // GET /api/transactions — List all transactions (Admin/Manager)
    ResponseEntity<?> getAllTransactions();

    // GET /api/transactions/{id} — Get details of a specific transaction
    ResponseEntity<?> getTransactionById(Long transactionId);

    // GET /api/transactions/account/{accountId} — Get transactions of an account (Customer/Employee)
    ResponseEntity<?> getTransactionsByAccountId(Long accountId);
}
