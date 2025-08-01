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
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long accountId;

	@Column(unique = true, nullable = false)
	private String accountNumber;
	private String accountType; // e.g., SAVINGS, CURRENT
	private Double balance;
	private Double overdraftLimit;
	private Date createdOn;
	private String status;

	private String accountHolderName;
	private String mobile;
	private String email;
	private String address;
	private String pan;

	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonIdentityReference(alwaysAsId = true)
	private User user;

	@ManyToOne
	@JoinColumn(name = "branch_id")
	@JsonIdentityReference(alwaysAsId = true)
	private Branch branch;
}
