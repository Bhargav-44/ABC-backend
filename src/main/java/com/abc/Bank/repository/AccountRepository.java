package com.abc.Bank.repository;

import com.abc.Bank.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository <Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);

    boolean existsByAccountNumber(String accountNumber);

    List<Account> findByAccountType(String accountType);

    List<Account> findByStatus(String status);
    List<Account> findByBalanceGreaterThanEqual(BigDecimal minimumBalance);

    List<Account> findByUserUserId(Long userId);
}


