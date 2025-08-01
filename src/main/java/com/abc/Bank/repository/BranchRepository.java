package com.abc.Bank.repository;

import com.abc.Bank.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    Optional<Branch> findByIfscCode(String ifscCode);

    // Check if a branch exists with the given IFSC code
    boolean existsByIfscCode(String ifscCode);

    // Find branches whose address contains a given keyword (case-insensitive)
    List<Branch> findByAddressContainingIgnoreCase(String addressPart);

}
