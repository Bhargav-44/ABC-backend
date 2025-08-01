package com.abc.Bank.service;

import com.abc.Bank.entity.LoanAccount;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface LoanAccountService {

    // POST /api/loans — Apply for a loan (Customer)
    ResponseEntity<?> applyForLoan(LoanAccount newLoan);

    // GET /api/loans — List all loan applications (Loan Officer/Admin)
    ResponseEntity<?> getAllLoans();

    // GET /api/loans/{id} — Get details of a specific loan account
    ResponseEntity<?> getLoanById(Long loanAccountId);

    // PUT /api/loans/{id} — Update loan status/details (Loan Officer/Admin)
    ResponseEntity<?> updateLoan(Long loanAccountId, LoanAccount updatedLoan);

    // DELETE /api/loans/{id} — Close loan account (Admin only)
    ResponseEntity<?> closeLoan(Long loanAccountId);

	ResponseEntity<?> getLoansByUserId(Long userId);

	ResponseEntity<?> getLoansByUsername(String username);
}
