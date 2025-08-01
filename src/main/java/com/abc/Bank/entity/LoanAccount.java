package com.abc.Bank.entity;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIdentityReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanAccount {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long loanAccountId;

	private String loanType;
	private Double loanAmount;
	private Double outstandingAmount;
	private Double interestRate;
	private Date startDate;
	private Date endDate;
	private String status;

	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonIdentityReference(alwaysAsId = true)
	private User user;

	@ManyToOne
	@JoinColumn(name = "branch_id")
	@JsonIdentityReference(alwaysAsId = true)
	private Branch branch;
}
