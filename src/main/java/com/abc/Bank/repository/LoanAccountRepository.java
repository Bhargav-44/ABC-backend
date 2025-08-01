package com.abc.Bank.repository;

import com.abc.Bank.entity.LoanAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface LoanAccountRepository extends JpaRepository<LoanAccount, Long> {

    // Find loans by user ID
    List<LoanAccount> findByUserUserId(Long userId);

    // Find loans by branch ID
    List<LoanAccount> findByBranchBranchId(Long branchId);

    // Find loans by status (e.g., ACTIVE, CLOSED)
    List<LoanAccount> findByStatus(String status);

    // Find loans starting between dates
    List<LoanAccount> findByStartDateBetween(Date startDate, Date endDate);

    // Find loans with outstanding amount greater than given amount
    List<LoanAccount> findByOutstandingAmountGreaterThan(Double amount);

    // Check if a loan of a specific type exists for a user
    boolean existsByUserUserIdAndLoanType(Long userId, String loanType);
    
    List<LoanAccount> findByUser_UserId(Long userId);
    List<LoanAccount> findByUser_Username(String username);
}
