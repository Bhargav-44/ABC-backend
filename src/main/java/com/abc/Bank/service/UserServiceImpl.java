package com.abc.Bank.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.abc.Bank.entity.User;
import com.abc.Bank.model.AuthRequest;
import com.abc.Bank.model.AuthResponse;
import com.abc.Bank.repository.UserRepository;
import com.abc.Bank.security.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authManager;
	private final JwtUtil jwtUtil;

	@Override
	public ResponseEntity<?> registerUser(AuthRequest request) {
		if (userRepository.existsByUsername(request.getUsername())) {
			return ResponseEntity.badRequest().body("Username already exists.");
		}

		User user = new User();
		user.setUsername(request.getUsername());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole(request.getRole().toUpperCase());
		user.setActive(true);
		user.setCreatedAt(LocalDateTime.now());

		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPhone(request.getPhone());
		user.setAddress(request.getAddress());
		user.setPan(request.getPan());

		user.setJoinDate(LocalDate.now());

		// Optional: override default branch if provided
		if (request.getBranch() != null) {
			user.setBranch(request.getBranch());
		}

		// Optional: set manager if provided
		if (request.getManager() != null) {
			user.setManager(request.getManager());
		}

		userRepository.save(user);
		return ResponseEntity.ok("User registered successfully.");
	}

	@Override
	public AuthResponse login(AuthRequest authRequest) {
		authManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
		final String token = jwtUtil.generateToken(authRequest.getUsername());
		return new AuthResponse(token, "Login successful");
	}

	@Override
	public ResponseEntity<?> getUserById(Long id) {
		User user = userRepository.findById(id).orElse(null);
		if (user == null) {
			return ResponseEntity.status(404).body("User with ID " + id + " not found.");
		}
		return ResponseEntity.ok(user);
	}
	
	@Override
	public ResponseEntity<?> updateUser(Long id, User updatedUser) {
		User existing = userRepository.findById(id).orElse(null);
		if (existing == null) {
			return ResponseEntity.status(404).body("Cannot update. User with ID " + id + " not found.");
		}

		if (updatedUser.getUsername() != null) {
			existing.setUsername(updatedUser.getUsername());
		}

		if (updatedUser.getName() != null) {
			existing.setName(updatedUser.getName());
		}
		if (updatedUser.getEmail() != null) {
			existing.setEmail(updatedUser.getEmail());
		}
		if (updatedUser.getPhone() != null) {
			existing.setPhone(updatedUser.getPhone());
		}
		if (updatedUser.getAddress() != null) {
			existing.setAddress(updatedUser.getAddress());
		}
		if (updatedUser.getPan() != null) {
			existing.setPan(updatedUser.getPan());
		}
		if (updatedUser.getRole() != null) {
			existing.setRole(updatedUser.getRole());
		}
		if (updatedUser.getJoinDate() != null) {
			existing.setJoinDate(updatedUser.getJoinDate());
		}
		if (updatedUser.getBranch() != null) {
			existing.setBranch(updatedUser.getBranch());
		}
		if (updatedUser.getManager() != null) {
			existing.setManager(updatedUser.getManager());
		}

		userRepository.save(existing);
		return ResponseEntity.ok("User updated successfully.");
	}


	@Override
	public ResponseEntity<?> getUserByUsername(String username) {
		User user = userRepository.findByUsername(username);
		if (user == null) {
			return ResponseEntity.status(404).body("User with username '" + username + "' not found.");
		}
		return ResponseEntity.ok(user);
	}


	@Override
	public ResponseEntity<?> deactivateUser(Long id) {
		User user = userRepository.findById(id).orElse(null);
		if (user == null) {
			return ResponseEntity.status(404).body("Cannot deactivate. User with ID " + id + " not found.");
		}

		user.setActive(false);
		userRepository.save(user);
		return ResponseEntity.ok("User deactivated successfully.");
	}
	
	@Override
	public ResponseEntity<?> getAllUsers() {
		List<User> users = userRepository.findAll();
		if (users.isEmpty()) {
			return ResponseEntity.status(204).body("No users found.");
		}
		return ResponseEntity.ok(users);
	}


}
