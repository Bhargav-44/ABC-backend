package com.abc.Bank.controller;

import com.abc.Bank.entity.Transaction;
import com.abc.Bank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // POST /api/transactions — Perform a transaction (Customer)
    @PostMapping
    public ResponseEntity<?> performTransaction(@RequestBody Transaction transaction) {
        return transactionService.performTransaction(transaction);
    }

    // GET /api/transactions — List all transactions (Admin/Manager)
    @GetMapping
    public ResponseEntity<?> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    // GET /api/transactions/{id} — Get details of a specific transaction
    @GetMapping("/{id}")
    public ResponseEntity<?> getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    // GET /api/transactions/account/{accountId} — Get transactions of an account (Customer/Employee)
    @GetMapping("/account/{accountId}")
    public ResponseEntity<?> getTransactionsByAccountId(@PathVariable Long accountId) {
        return transactionService.getTransactionsByAccountId(accountId);
    }
}
