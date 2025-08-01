package com.abc.Bank.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;

	@Column(unique = true, nullable = false)
	private String username;

	@Column(nullable = false)
	private String password;

	@Column(nullable = false)
	private String role; // CUSTOMER, MANAGER, ADMIN, LOAN_OFFICER etc.

	private String name;
	private String email;
	private String phone;
	private String address;
	private String pan;

	@Column(nullable = false, columnDefinition = "TINYINT(1) DEFAULT 1")
	private boolean isActive = true;

	private LocalDateTime createdAt = LocalDateTime.now();

	private LocalDate joinDate;

	@ManyToOne
	@JoinColumn(name = "branch_id")
	private Branch branch;

	@ManyToOne
	@JoinColumn(name = "manager_id")
	private User manager;

	@PrePersist
	public void assignDefaultBranchIfEmployee() {
		if (this.branch == null && this.role != null) {
			this.branch = Branch.builder().branchId(1L).build(); // only branchId needed for reference
		}
	}

}
