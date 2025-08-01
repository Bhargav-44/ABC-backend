package com.abc.Bank.service;

import com.abc.Bank.entity.LoanRepayment;
import com.abc.Bank.repository.LoanRepaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanRepaymentServiceImpl implements LoanRepaymentService {

    @Autowired
    private LoanRepaymentRepository repaymentRepository;

    @Override
    public LoanRepayment addRepayment(LoanRepayment repayment) {
        return repaymentRepository.save(repayment);
    }

    @Override
    public LoanRepayment getRepaymentById(Long repaymentId) {
        Optional<LoanRepayment> repayment = repaymentRepository.findById(repaymentId);
        return repayment.orElse(null);
    }

    @Override
    public void deleteRepayment(Long repaymentId) {
        repaymentRepository.deleteById(repaymentId);
    }

    @Override
    public List<LoanRepayment> getRepaymentsByLoanAccountId(Long loanAccountId) {
        return repaymentRepository.findByLoanAccount_LoanAccountId(loanAccountId);
    }

    @Override
    public LoanRepayment updateRepayment(Long repaymentId, LoanRepayment updatedRepayment) {
        LoanRepayment existing = repaymentRepository.findById(repaymentId)
            .orElseThrow(() -> new RuntimeException("Repayment not found"));

        if (updatedRepayment.getPaymentDate() != null)
            existing.setPaymentDate(updatedRepayment.getPaymentDate());
        
        if (updatedRepayment.getMonth() != null)
            existing.setMonth(updatedRepayment.getMonth());

        if (updatedRepayment.getAmountPaid() != null)
            existing.setAmountPaid(updatedRepayment.getAmountPaid());

        if (updatedRepayment.getPrincipalComponent() != null)
            existing.setPrincipalComponent(updatedRepayment.getPrincipalComponent());

        if (updatedRepayment.getInterestComponent() != null)
            existing.setInterestComponent(updatedRepayment.getInterestComponent());

        if (updatedRepayment.getRemainingOutstanding() != null)
            existing.setRemainingOutstanding(updatedRepayment.getRemainingOutstanding());

        if (updatedRepayment.getTotalLoanAmount() != null)
            existing.setTotalLoanAmount(updatedRepayment.getTotalLoanAmount());

        if (updatedRepayment.getTotalEMIs() != null)
            existing.setTotalEMIs(updatedRepayment.getTotalEMIs());

        if (updatedRepayment.getEmisPaid() != null)
            existing.setEmisPaid(updatedRepayment.getEmisPaid());

        if (updatedRepayment.getEmisRemaining() != null)
            existing.setEmisRemaining(updatedRepayment.getEmisRemaining());

        if (updatedRepayment.getStatus() != null)
            existing.setStatus(updatedRepayment.getStatus());

        if (updatedRepayment.getLoanAccount() != null)
            existing.setLoanAccount(updatedRepayment.getLoanAccount());

        return repaymentRepository.save(existing);
    }

}
