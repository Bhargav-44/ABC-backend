package com.abc.Bank.service;

import com.abc.Bank.entity.Branch;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
public interface BranchService {

    // Create a new branch
    ResponseEntity<?> createBranch(Branch branch);

    // Retrieve all branches
    ResponseEntity<?> getAllBranches();

    // Get details of a specific branch by ID
    ResponseEntity<?> getBranchById(Long branchId);

    // Update branch details
    ResponseEntity<?> updateBranch(Long branchId, Branch updatedBranch);

    // Delete (or deactivate) a branch
    ResponseEntity<?> deleteBranch(Long branchId);
}
