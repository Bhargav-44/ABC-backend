package com.abc.Bank.controller;

import com.abc.Bank.entity.Branch;
import com.abc.Bank.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/branches")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;

    // GET /branches — list all branches (Employee, Clerk, Admin)
    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> getAllBranches() {
        return branchService.getAllBranches();
    }

    // GET /branches/{id} — get branch details by ID
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> getBranchById(@PathVariable Long id) {
        return branchService.getBranchById(id);
    }

    // POST /branches — create new branch (Clerk/Admin)
    @PostMapping("/create")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> createBranch(@RequestBody Branch newBranch) {
        System.out.println("RequestBody => " + newBranch);
        return branchService.createBranch(newBranch);
    }

    // PUT /branches/{id} — update branch (Clerk/Admin)
    @PutMapping("/{id}")
//    @PreAuthorize("hasAnyRole('CLERK','ADMIN')")
    public ResponseEntity<?> updateBranch(@PathVariable Long id, @RequestBody Branch updatedBranch) {
        return branchService.updateBranch(id, updatedBranch);
    }

    // DELETE /branches/{id} — remove branch (Admin only)
    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteBranch(@PathVariable Long id) {
        return branchService.deleteBranch(id);
    }
}
