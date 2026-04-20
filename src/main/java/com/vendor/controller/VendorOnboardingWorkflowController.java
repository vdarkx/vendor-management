package com.vendor.controller;

import com.vendor.dto.workflow.WorkflowActionRequest;
import com.vendor.dto.workflow.WorkflowResponse;
import com.vendor.service.VendorOnboardingWorkflowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/onboarding-workflow")
@RequiredArgsConstructor
public class VendorOnboardingWorkflowController {

    private final VendorOnboardingWorkflowService workflowService;

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasAnyRole('PROCUREMENT','LEGAL','FINANCE','ADMIN')")
    public ResponseEntity<WorkflowResponse> approveStage(
            @PathVariable Long id,
            @Valid @RequestBody WorkflowActionRequest request) {
        return ResponseEntity.ok(workflowService.approveStage(id, request));
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('PROCUREMENT','LEGAL','FINANCE','ADMIN')")
    public ResponseEntity<WorkflowResponse> rejectStage(
            @PathVariable Long id,
            @Valid @RequestBody WorkflowActionRequest request) {
        return ResponseEntity.ok(workflowService.rejectStage(id, request));
    }
}
