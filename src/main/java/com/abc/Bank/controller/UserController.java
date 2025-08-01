package com.abc.Bank.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.abc.Bank.entity.User;
import com.abc.Bank.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
//@PreAuthorize("hasRole('ROLE_ADMIN')")
public class UserController {

	private final UserService userService;

	@GetMapping("/{id}")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<?> getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}

	@PutMapping("/{id}")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
		return userService.updateUser(id, updatedUser);
	}

	@PutMapping("/delete/F{id}")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<?> deactivateUser(@PathVariable Long id) {
		return userService.deactivateUser(id);
	}

	@GetMapping("/username/{username}")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<?> findByUsername(@PathVariable String username) {
		return userService.getUserByUsername(username);
	}
	
	@GetMapping
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<?> getAllUsers() {
		return userService.getAllUsers();
	}
}
