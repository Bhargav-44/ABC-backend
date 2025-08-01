package com.abc.Bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abc.Bank.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByUsername(String username);

	Boolean existsByUsername(String username);
}
