package com.abc.Bank.service;

import com.abc.Bank.entity.Branch;
import com.abc.Bank.repository.BranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;

    @Override
    public ResponseEntity<?> createBranch(Branch branch) {
        if (branch.getIfscCode() == null || branch.getIfscCode().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("IFSC code is required to create a branch.");
        }
        if (branchRepository.existsByIfscCode(branch.getIfscCode())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Branch with IFSC code '" + branch.getIfscCode() + "' already exists.");
        }

        Branch saved = branchRepository.save(branch);
        URI location = URI.create("/branches/" + saved.getBranchId());
        return ResponseEntity.created(location).body(saved);
    }

    @Override
    public ResponseEntity<?> getAllBranches() {
        List<Branch> list = branchRepository.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No branches found.");
        }
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<?> getBranchById(Long branchId) {
        Optional<Branch> optional = branchRepository.findById(branchId);
        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Branch with ID " + branchId + " not found.");
        }
    }

    @Override
    public ResponseEntity<?> updateBranch(Long branchId, Branch updatedBranch) {
        Optional<Branch> optional = branchRepository.findById(branchId);
        if (optional.isPresent()) {
            Branch existing = optional.get();

            existing.setIfscCode(updatedBranch.getIfscCode());
            existing.setAddress(updatedBranch.getAddress());

            Branch saved = branchRepository.save(existing);
            return ResponseEntity.ok(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Cannot update. Branch with ID " + branchId + " not found.");
        }
    }

    @Override
    public ResponseEntity<?> deleteBranch(Long branchId) {
        Optional<Branch> optional = branchRepository.findById(branchId);
        if (optional.isPresent()) {
            branchRepository.deleteById(branchId);
            return ResponseEntity.ok("Branch with ID " + branchId + " deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Cannot delete. Branch with ID " + branchId + " not found.");
        }
    }
}
