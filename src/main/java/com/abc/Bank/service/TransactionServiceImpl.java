package com.abc.Bank.service;

import com.abc.Bank.entity.Account;
import com.abc.Bank.entity.Branch;
import com.abc.Bank.entity.Transaction;
import com.abc.Bank.entity.User;
import com.abc.Bank.repository.AccountRepository;
import com.abc.Bank.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    @Override
    public ResponseEntity<?> performTransaction(Transaction transaction) {
        try {
            // 1. Validate amount and type
            if (transaction.getAmount() == null || transaction.getAmount() <= 0) {
                return ResponseEntity.badRequest().body("Invalid transaction amount");
            }
            if (transaction.getType() == null) {
                return ResponseEntity.badRequest().body("Transaction type is required");
            }

            // 2. Fetch sender and receiver accounts from DB
            Account sender = null;
            Account receiver = null;

            if (transaction.getSenderAccount() != null && transaction.getSenderAccount().getAccountId() != null) {
                Optional<Account> senderOpt = accountRepository.findById(transaction.getSenderAccount().getAccountId());
                if (senderOpt.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sender account not found");
                }
                sender = senderOpt.get();
            }

            if (transaction.getReceiverAccount() != null && transaction.getReceiverAccount().getAccountId() != null) {
                Optional<Account> receiverOpt = accountRepository.findById(transaction.getReceiverAccount().getAccountId());
                if (receiverOpt.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Receiver account not found");
                }
                receiver = receiverOpt.get();
            }

            double amount = transaction.getAmount();

            // 3. Perform transaction based on type
            switch (transaction.getType().toUpperCase()) {
                case "DEPOSIT":
                    if (receiver == null) {
                        return ResponseEntity.badRequest().body("Receiver account is required for deposit");
                    }
                    receiver.setBalance(receiver.getBalance() + amount);
                    accountRepository.save(receiver);
                    transaction.setAccount(receiver);
                    break;

                case "WITHDRAWAL":
                    if (sender == null) {
                        return ResponseEntity.badRequest().body("Sender account is required for withdrawal");
                    }
                    if (sender.getBalance() < amount) {
                        return ResponseEntity.badRequest().body("Insufficient balance in sender account");
                    }
                    sender.setBalance(sender.getBalance() - amount);
                    accountRepository.save(sender);
                    transaction.setAccount(sender);
                    break;

                case "TRANSFER":
                    if (sender == null || receiver == null) {
                        return ResponseEntity.badRequest().body("Both sender and receiver accounts are required for transfer");
                    }
                    if (sender.getBalance() < amount) {
                        return ResponseEntity.badRequest().body("Insufficient balance in sender account");
                    }
                    sender.setBalance(sender.getBalance() - amount);
                    receiver.setBalance(receiver.getBalance() + amount);
                    accountRepository.save(sender);
                    accountRepository.save(receiver);
                    transaction.setAccount(sender); // typically the sender is considered the actor
                    break;

                default:
                    return ResponseEntity.badRequest().body("Invalid transaction type");
            }

            // 4. Save transaction
            Transaction savedTransaction = transactionRepository.save(transaction);

            // 5. Sanitize response (hide sensitive info)
            // Return only accountId for sender/receiver
            // For sender and receiver, return only accountId
            if (savedTransaction.getSenderAccount() != null) {
                sender = new Account();
                sender.setAccountId(savedTransaction.getSenderAccount().getAccountId());
                savedTransaction.setSenderAccount(sender);
            }

            if (savedTransaction.getReceiverAccount() != null) {
                receiver = new Account();
                receiver.setAccountId(savedTransaction.getReceiverAccount().getAccountId());
                savedTransaction.setReceiverAccount(receiver);
            }

// Clean the main account's nested fields
            if (savedTransaction.getAccount() != null) {
                Account acc = savedTransaction.getAccount();

                // Remove sensitive data
                acc.setPan(null);  // sensitive
                if (acc.getUser() != null) {
                    User user = acc.getUser();
                    user.setPassword(null);
                    user.setPan(null);
                    user.setAddress(null);
                    user.setRole(null);
                    user.setCreatedAt(null);  // internal use only
                }
                if (acc.getBranch() != null) {
                    Branch branch = acc.getBranch();
                    branch.setAddress(null); // optional, if not used
                }
            }


            // 6. Return safe, clean response
            return new ResponseEntity<>(savedTransaction, HttpStatus.CREATED);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Transaction failed: " + e.getMessage());
        }
    }



    @Override
    public ResponseEntity<?> getAllTransactions() {
        List<Transaction> transactions = transactionRepository.findAll();
        if (transactions.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No transactions found.");
        }
        return ResponseEntity.ok(transactions);
    }


    @Override
    public ResponseEntity<?> getTransactionById(Long transactionId) {
        Optional<Transaction> transaction = transactionRepository.findById(transactionId);
        if (transaction.isPresent()) {
            return ResponseEntity.ok(transaction.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Transaction with ID " + transactionId + " not found.");
    }


    @Override
    public ResponseEntity<?> getTransactionsByAccountId(Long accountId) {
//        List<Transaction> transactions = transactionRepository.findByAccountAccountId(accountId);
        List<Transaction> transactions = transactionRepository.findBySenderAccount_AccountIdOrReceiverAccount_AccountId(accountId, accountId);
        if (transactions.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No transactions found for account ID: " + accountId);
        }
        return ResponseEntity.ok(transactions);
    }

}
