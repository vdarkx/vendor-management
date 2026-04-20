package com.vendor.controller;

import com.vendor.entity.VendorOnboardingWorkflow;
import com.vendor.service.VendorOnboardingWorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/onboarding-workflow")
@RequiredArgsConstructor
public class VendorOnboardingWorkflowController {

    private final VendorOnboardingWorkflowService workflowService;

    @PutMapping("/{id}/approve")
    public ResponseEntity<VendorOnboardingWorkflow> approveStage(
            @PathVariable Long id, 
            @RequestBody VendorOnboardingWorkflow workflow) {
        Long assignedUserId = workflow.getAssignedTo() != null ? workflow.getAssignedTo().getId() : null;
        return ResponseEntity.ok(workflowService.approveStage(id, assignedUserId, workflow.getRemarks()));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<VendorOnboardingWorkflow> rejectStage(
            @PathVariable Long id, 
            @RequestBody VendorOnboardingWorkflow workflow) {
        Long assignedUserId = workflow.getAssignedTo() != null ? workflow.getAssignedTo().getId() : null;
        return ResponseEntity.ok(workflowService.rejectStage(id, assignedUserId, workflow.getRemarks()));
    }
}
