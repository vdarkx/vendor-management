package com.vendor.controller;

import com.vendor.dto.contract.ContractApprovalRequest;
import com.vendor.dto.contract.ContractCreateRequest;
import com.vendor.dto.contract.ContractRenewRequest;
import com.vendor.dto.contract.ContractResponse;
import com.vendor.service.ContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROCUREMENT')")
    public ResponseEntity<ContractResponse> createContract(@Valid @RequestBody ContractCreateRequest request) {
        return ResponseEntity.ok(contractService.createContract(request));
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasAnyRole('ADMIN','LEGAL','FINANCE')")
    public ResponseEntity<ContractResponse> approveContract(@PathVariable Long id, @Valid @RequestBody ContractApprovalRequest request) {
        return ResponseEntity.ok(contractService.approveContract(id, request));
    }

    @PutMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('ADMIN','PROCUREMENT')")
    public ResponseEntity<ContractResponse> activateContract(@PathVariable Long id) {
        return ResponseEntity.ok(contractService.activateContract(id));
    }

    @PutMapping("/{id}/renew")
    @PreAuthorize("hasAnyRole('ADMIN','PROCUREMENT')")
    public ResponseEntity<ContractResponse> renewContract(@PathVariable Long id, @Valid @RequestBody ContractRenewRequest request) {
        return ResponseEntity.ok(contractService.renewContract(id, request));
    }

    @PutMapping("/{id}/terminate")
    @PreAuthorize("hasAnyRole('ADMIN','PROCUREMENT')")
    public ResponseEntity<ContractResponse> terminateContract(@PathVariable Long id) {
        return ResponseEntity.ok(contractService.terminateContract(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROCUREMENT','LEGAL','FINANCE')")
    public ResponseEntity<Page<ContractResponse>> listContracts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(contractService.getContracts(page, size, sortBy, direction));
    }
}
