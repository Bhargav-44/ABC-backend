package com.abc.Bank.controller;

import com.abc.Bank.entity.LoanAccount;
import com.abc.Bank.service.LoanAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanAccountController {

    private final LoanAccountService loanAccountService;

    // POST /api/loans — Apply for a loan (Customer)
    @PostMapping
    public ResponseEntity<?> applyForLoan(@RequestBody LoanAccount newLoan) {
        return loanAccountService.applyForLoan(newLoan);
    }

    // GET /api/loans — List all loan applications (Loan Officer/Admin)
    @GetMapping
    public ResponseEntity<?> getAllLoans() {
        return loanAccountService.getAllLoans();
    }

    // GET /api/loans/{id} — Get details of a specific loan account
    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanById(@PathVariable("id") Long loanAccountId) {
        return loanAccountService.getLoanById(loanAccountId);
    }

    // PUT /api/loans/{id} — Update loan status/details (Loan Officer/Admin)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoan(@PathVariable("id") Long loanAccountId, @RequestBody LoanAccount updatedLoan) {
        return loanAccountService.updateLoan(loanAccountId, updatedLoan);
    }

    // DELETE /api/loans/{id} — Close loan account (Admin only)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> closeLoan(@PathVariable("id") Long loanAccountId) {
        return loanAccountService.closeLoan(loanAccountId);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getLoansByUserId(@PathVariable("userId") Long userId) {
        return loanAccountService.getLoansByUserId(userId);
    }

    // GET /api/loans/username/{username} — Get loan accounts by username
    @GetMapping("/username/{username}")
    public ResponseEntity<?> getLoansByUsername(@PathVariable("username") String username) {
        return loanAccountService.getLoansByUsername(username);
    }
}
