package com.abc.Bank.controller;

import com.abc.Bank.entity.Account;
import com.abc.Bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;


    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_LOAN_OFFICER', 'ROLE_CLERK')")
    public ResponseEntity<?> getAllAccounts() {
        return accountService.getAllAccounts();
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_LOAN_OFFICER', 'ROLE_CLERK')")
    public ResponseEntity<?> getAccountById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }


    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_LOAN_OFFICER', 'ROLE_CLERK')")
    public ResponseEntity<?> createAccount(@RequestBody Account newAccount) {
        return accountService.createAccount(newAccount);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_CUSTOMER','ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_LOAN_OFFICER', 'ROLE_CLERK')")
    public ResponseEntity<?> updateAccount(@PathVariable Long id, @RequestBody Account updatedAccount) {
        return accountService.updateAccount(id, updatedAccount);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_LOAN_OFFICER', 'ROLE_CLERK')")
    public ResponseEntity<?> getAccountsByUserId(@PathVariable Long userId) {
        return accountService.getAccountsByUserId(userId);
    }


    @PutMapping("/close/{id}")
    @PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_LOAN_OFFICER', 'ROLE_CLERK')")
    public ResponseEntity<?> closeAccount(@PathVariable Long id) {
        return accountService.closeAccount(id);
    }
}
