package com.abc.Bank.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.abc.Bank.entity.User;
import com.abc.Bank.model.AuthRequest;
import com.abc.Bank.model.AuthResponse;

@Service
public interface UserService {
	ResponseEntity<?> registerUser(AuthRequest request);

	AuthResponse login(@RequestBody AuthRequest authRequest);

	ResponseEntity<?> getUserById(Long id);

	ResponseEntity<?> deactivateUser(Long id);

	ResponseEntity<?> updateUser(Long id, User updatedUser);

	ResponseEntity<?> getUserByUsername(String username);

	ResponseEntity<?> getAllUsers();
}