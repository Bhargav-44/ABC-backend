package com.abc.Bank.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanRepayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long repaymentId;

    @ManyToOne
    @JoinColumn(name = "loan_account_id")
    private LoanAccount loanAccount;

    @Column(nullable = false)
    private LocalDateTime paymentDate;

    @Column(nullable = false)
    private Integer month;

    @Column(nullable = false)
    private BigDecimal amountPaid;

    @Column(nullable = false)
    private BigDecimal principalComponent;

    @Column(nullable = false)
    private BigDecimal interestComponent;

    @Column(nullable = false)
    private BigDecimal remainingOutstanding;
    
    @Column(nullable = false)
    private BigDecimal totalLoanAmount;

    @Column(nullable = false)
    private Integer totalEMIs;

    @Column(nullable = false)
    private Integer emisPaid;

    @Column(nullable = false)
    private Integer emisRemaining;

    @Column(nullable = false)
    private String status; // SUCCESS, FAILED, PENDING etc.
}
