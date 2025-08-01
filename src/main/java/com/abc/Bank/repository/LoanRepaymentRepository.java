package com.abc.Bank.repository;

import com.abc.Bank.entity.LoanRepayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepaymentRepository extends JpaRepository<LoanRepayment, Long> {
	List<LoanRepayment> findByLoanAccount_LoanAccountId(Long loanAccountId);
}