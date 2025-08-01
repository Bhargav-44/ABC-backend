package com.abc.Bank.controller;

import com.abc.Bank.model.AuthRequest;
import com.abc.Bank.model.AuthResponse;
import com.abc.Bank.service.UserService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserService userService;

	@PostMapping("/login")
	public AuthResponse login(@RequestBody AuthRequest authRequest) {
		return userService.login(authRequest);
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody AuthRequest request) {
		return userService.registerUser(request);
	}
}
