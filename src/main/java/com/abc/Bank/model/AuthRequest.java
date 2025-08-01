package com.abc.Bank.model;

import java.time.LocalDate;

import com.abc.Bank.entity.Branch;
import com.abc.Bank.entity.User;

import lombok.Data;

@Data
public class AuthRequest {
	private String username;
	private String password;
	private String role;

	private String name;
	private String email;
	private String phone;
	private String address;
	private String pan;

	private LocalDate joinDate;     

	private Branch branch;        
	private User manager;      
}
