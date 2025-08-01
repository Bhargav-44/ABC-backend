package com.abc.Bank.service;

import com.abc.Bank.entity.LoanRepayment;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface LoanRepaymentService {
    LoanRepayment getRepaymentById(Long repaymentId);
    void deleteRepayment(Long repaymentId);
    
    List<LoanRepayment> getRepaymentsByLoanAccountId(Long loanAccountId);
    LoanRepayment addRepayment(LoanRepayment repayment);
    LoanRepayment updateRepayment(Long repaymentId, LoanRepayment updatedRepayment);
}