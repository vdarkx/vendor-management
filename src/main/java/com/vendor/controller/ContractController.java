package com.vendor.controller;

import com.vendor.entity.Contract;
import com.vendor.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @PostMapping
    public ResponseEntity<Contract> createContract(@RequestBody Contract contract) {
        Long vendorId = contract.getVendor() != null ? contract.getVendor().getId() : null;
        return ResponseEntity.ok(contractService.createContract(vendorId, contract));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<Contract> approveContract(@PathVariable Long id, @RequestBody(required = false) Contract contract) {
        // Since no ContractApproval DTO is present, we pass nulls or dummy/extracted info.
        return ResponseEntity.ok(contractService.approveContract(id, null, null, null));
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<Contract> activateContract(@PathVariable Long id) {
        return ResponseEntity.ok(contractService.activateContract(id));
    }

    @PutMapping("/{id}/renew")
    public ResponseEntity<Contract> renewContract(@PathVariable Long id, @RequestBody Contract contract) {
        return ResponseEntity.ok(contractService.renewContract(id, contract.getEndDate()));
    }

    @PutMapping("/{id}/terminate")
    public ResponseEntity<Contract> terminateContract(@PathVariable Long id) {
        return ResponseEntity.ok(contractService.terminateContract(id));
    }
}
