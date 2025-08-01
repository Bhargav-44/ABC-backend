package com.abc.Bank.service;

import com.abc.Bank.entity.Account;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;



@Service
public interface AccountService {

    ResponseEntity<?> createAccount(Account newAccount);

    // GET /api/accounts — Get all accounts (Employee only)
    ResponseEntity<?> getAllAccounts();

    // GET /api/accounts/{id} — Get account details by account number
    ResponseEntity<?> getAccountById(Long accountId);

    // PUT /api/accounts/{id} — Update account details (Clerk/Admin)
    ResponseEntity<?> updateAccount(Long accountId, Account updatedAccount);

    // DELETE /api/accounts/{id} — Close account (Admin only)
    ResponseEntity<?> closeAccount(Long accountId);
    
    ResponseEntity<?> getAccountsByUserId(Long userId);

}
