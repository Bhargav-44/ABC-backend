package com.abc.Bank.service;

import com.abc.Bank.entity.LoanAccount;
import com.abc.Bank.repository.LoanAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanAccountServiceImpl implements LoanAccountService {

    private final LoanAccountRepository loanAccountRepository;

    @Override
    public ResponseEntity<?> applyForLoan(LoanAccount newLoan) {
        // Set initial status if not set
        if (newLoan.getStatus() == null) {
            newLoan.setStatus("PENDING");
        }
        // Set default startDate if not set
        if (newLoan.getStartDate() == null) {
            newLoan.setStartDate(new Date());
        }
        LoanAccount savedLoan = loanAccountRepository.save(newLoan);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLoan);
    }

    @Override
    public ResponseEntity<?> getAllLoans() {
        List<LoanAccount> loans = loanAccountRepository.findAll();
        if (loans.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No loan accounts found.");
        }
        return ResponseEntity.ok(loans);
    }
    
    @Override
    public ResponseEntity<?> getLoansByUserId(Long userId) {
        List<LoanAccount> loans = loanAccountRepository.findByUser_UserId(userId);
        return ResponseEntity.ok(loans);
    }

    @Override
    public ResponseEntity<?> getLoansByUsername(String username) {
        List<LoanAccount> loans = loanAccountRepository.findByUser_Username(username);
        return ResponseEntity.ok(loans);
    }


    @Override
    public ResponseEntity<?> getLoanById(Long loanAccountId) {
        Optional<LoanAccount> loanOpt = loanAccountRepository.findById(loanAccountId);
        if (loanOpt.isPresent()) {
            return ResponseEntity.ok(loanOpt.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Loan account with ID " + loanAccountId + " not found.");
    }


    @Override
    public ResponseEntity<?> updateLoan(Long loanAccountId, LoanAccount updatedLoan) {
        Optional<LoanAccount> loanOpt = loanAccountRepository.findById(loanAccountId);
        if (loanOpt.isPresent()) {
            LoanAccount existingLoan = loanOpt.get();

            if (updatedLoan.getLoanType() != null)
                existingLoan.setLoanType(updatedLoan.getLoanType());

            if (updatedLoan.getLoanAmount() != null)
                existingLoan.setLoanAmount(updatedLoan.getLoanAmount());

            if (updatedLoan.getOutstandingAmount() != null)
                existingLoan.setOutstandingAmount(updatedLoan.getOutstandingAmount());

            if (updatedLoan.getInterestRate() != null)
                existingLoan.setInterestRate(updatedLoan.getInterestRate());

            if (updatedLoan.getStartDate() != null)
                existingLoan.setStartDate(updatedLoan.getStartDate());

            if (updatedLoan.getEndDate() != null)
                existingLoan.setEndDate(updatedLoan.getEndDate());

            if (updatedLoan.getStatus() != null)
                existingLoan.setStatus(updatedLoan.getStatus());

            if (updatedLoan.getUser() != null)
                existingLoan.setUser(updatedLoan.getUser());

            if (updatedLoan.getBranch() != null)
                existingLoan.setBranch(updatedLoan.getBranch());

            LoanAccount saved = loanAccountRepository.save(existingLoan);
            return ResponseEntity.ok(saved);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Cannot update. Loan account with ID " + loanAccountId + " not found.");
    }


    @Override
    public ResponseEntity<?> closeLoan(Long loanAccountId) {
        return loanAccountRepository.findById(loanAccountId).map(existing -> {
            existing.setStatus("CLOSED");
            loanAccountRepository.save(existing);
            return ResponseEntity.ok("Loan account with ID " + loanAccountId + " has been closed successfully.");
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Cannot close. Loan account with ID " + loanAccountId + " not found."));
    }

}
