package com.abc.Bank.controller;

import com.abc.Bank.entity.LoanRepayment;
import com.abc.Bank.service.LoanRepaymentService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repayments")
@RequiredArgsConstructor
public class LoanRepaymentController {

    private final LoanRepaymentService loanRepaymentService;

    // Add a new repayment
    @PostMapping
    public ResponseEntity<LoanRepayment> addRepayment(@RequestBody LoanRepayment repayment) {
        LoanRepayment saved = loanRepaymentService.addRepayment(repayment);
        return ResponseEntity.ok(saved);
    }

    // Get a repayment by its ID
    @GetMapping("/{id}")
    public ResponseEntity<LoanRepayment> getRepaymentById(@PathVariable Long id) {
        LoanRepayment repayment = loanRepaymentService.getRepaymentById(id);
        return ResponseEntity.ok(repayment);
    }

    // Delete a repayment by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRepayment(@PathVariable Long id) {
        loanRepaymentService.deleteRepayment(id);
        return ResponseEntity.noContent().build();
    }

    // Get all repayments for a specific loan account
    @GetMapping("/loan/{loanAccountId}")
    public ResponseEntity<List<LoanRepayment>> getRepaymentsByLoanAccountId(@PathVariable Long loanAccountId) {
        List<LoanRepayment> repayments = loanRepaymentService.getRepaymentsByLoanAccountId(loanAccountId);
        return ResponseEntity.ok(repayments);
    }
    
    @PutMapping("/{repaymentId}")
    public ResponseEntity<LoanRepayment> updateRepayment(@PathVariable Long repaymentId, @RequestBody LoanRepayment repayment) {
        return ResponseEntity.ok(loanRepaymentService.updateRepayment(repaymentId, repayment));
    }
}
