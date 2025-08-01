package com.abc.Bank.service;

import com.abc.Bank.entity.Account;
import com.abc.Bank.entity.Branch;
import com.abc.Bank.entity.User;
import com.abc.Bank.repository.AccountRepository;
import com.abc.Bank.repository.BranchRepository;
import com.abc.Bank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final BranchRepository branchRepository;

    @Override
    public ResponseEntity<?> createAccount(Account newAccount) {
        if (newAccount.getAccountNumber() != null &&
                accountRepository.existsByAccountNumber(newAccount.getAccountNumber())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Account with number '" + newAccount.getAccountNumber() + "' already exists.");
        }

        // Fetch and attach full User entity
        if (newAccount.getUser() != null && newAccount.getUser().getUserId() != null) {
            Optional<User> userOpt = userRepository.findById(newAccount.getUser().getUserId());
            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("User with ID " + newAccount.getUser().getUserId() + " not found.");
            }
            newAccount.setUser(userOpt.get());
        }

        // Fetch and attach full Branch entity
        if (newAccount.getBranch() != null && newAccount.getBranch().getBranchId() != null) {
            Optional<Branch> branchOpt = branchRepository.findById(newAccount.getBranch().getBranchId());
            if (branchOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Branch with ID " + newAccount.getBranch().getBranchId() + " not found.");
            }
            newAccount.setBranch(branchOpt.get());
        }

        newAccount.setCreatedOn(new Date());
        newAccount.setStatus("UNVERIFIED");

        Account saved = accountRepository.save(newAccount);

        if (saved.getUser() != null) {
            saved.getUser().setPassword(null);
        }

        URI location = URI.create("/api/accounts/" + saved.getAccountId());
        return ResponseEntity.created(location).body(saved);
    }

    @Override
    public ResponseEntity<?> getAllAccounts() {
        List<Account> list = accountRepository.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No accounts found.");
        }

        for (Account account : list) {
            if (account.getUser() != null) {
                account.getUser().setPassword(null);
            }
        }

        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<?> getAccountById(Long accountId) {
        Optional<Account> optional = accountRepository.findById(accountId);
        if (optional.isPresent()) {
            Account account = optional.get();
            if (account.getUser() != null) {
                account.getUser().setPassword(null);
            }
            return ResponseEntity.ok(account);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Account with ID " + accountId + " not found.");
        }
    }

    @Override
    public ResponseEntity<?> updateAccount(Long accountId, Account updatedAccount) {
        Optional<Account> optional = accountRepository.findById(accountId);
        if (optional.isPresent()) {
            Account existing = optional.get();

            if (updatedAccount.getAccountType() != null) {
                existing.setAccountType(updatedAccount.getAccountType());
            }
            if (updatedAccount.getBalance() != null) {
                existing.setBalance(updatedAccount.getBalance());
            }
            if (updatedAccount.getOverdraftLimit() != null) {
                existing.setOverdraftLimit(updatedAccount.getOverdraftLimit());
            }
            if (updatedAccount.getStatus() != null) {
                existing.setStatus(updatedAccount.getStatus());
            }
            if (updatedAccount.getAccountHolderName() != null) {
                existing.setAccountHolderName(updatedAccount.getAccountHolderName());
            }
            if (updatedAccount.getMobile() != null) {
                existing.setMobile(updatedAccount.getMobile());
            }
            if (updatedAccount.getEmail() != null) {
                existing.setEmail(updatedAccount.getEmail());
            }
            if (updatedAccount.getAddress() != null) {
                existing.setAddress(updatedAccount.getAddress());
            }
            if (updatedAccount.getPan() != null) {
                existing.setPan(updatedAccount.getPan());
            }

            if (updatedAccount.getBranch() != null) {
                Optional<Branch> branchOpt = branchRepository.findById(updatedAccount.getBranch().getBranchId());
                if (branchOpt.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body("Branch with ID " + updatedAccount.getBranch().getBranchId() + " not found.");
                }
                existing.setBranch(branchOpt.get());
            }

            Account saved = accountRepository.save(existing);
            if (saved.getUser() != null) {
                saved.getUser().setPassword(null);
            }
            return ResponseEntity.ok(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Cannot update. Account with ID " + accountId + " not found.");
        }
    }

    @Override
    public ResponseEntity<?> closeAccount(Long accountId) {
        return accountRepository.findById(accountId).map(existing -> {
            existing.setStatus("CLOSED");
            accountRepository.save(existing);
            return ResponseEntity.ok("Account with ID " + accountId + " has been closed.");
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Cannot close. Account with ID " + accountId + " not found."));
    }
    
    @Override
    public ResponseEntity<?> getAccountsByUserId(Long userId) {
        List<Account> accounts = (List<Account>) accountRepository.findByUserUserId(userId);
        if (accounts.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(accounts);
    }
}
