package com.vendor.service.impl;

import com.vendor.entity.User;
import com.vendor.entity.Vendor;
import com.vendor.entity.VendorOnboardingWorkflow;
import com.vendor.entity.enums.StageStatus;
import com.vendor.entity.enums.VendorStatus;
import com.vendor.entity.enums.WorkflowStage;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.repository.UserRepository;
import com.vendor.repository.VendorOnboardingWorkflowRepository;
import com.vendor.repository.VendorRepository;
import com.vendor.service.VendorOnboardingWorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class VendorOnboardingWorkflowServiceImpl implements VendorOnboardingWorkflowService {

    private final VendorOnboardingWorkflowRepository workflowRepository;
    private final VendorRepository vendorRepository;
    private final UserRepository userRepository;

    @Override
    public VendorOnboardingWorkflow initiateWorkflow(Vendor vendor) {
        VendorOnboardingWorkflow workflow = VendorOnboardingWorkflow.builder()
                .vendor(vendor)
                .currentStage(WorkflowStage.PROCUREMENT_REVIEW)
                .stageStatus(StageStatus.PENDING)
                .build();
        return workflowRepository.save(workflow);
    }

    @Override
    public VendorOnboardingWorkflow approveStage(Long workflowId, Long assignedUserId, String remarks) {
        VendorOnboardingWorkflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new ResourceNotFoundException("Workflow not found"));

        User user = userRepository.findById(assignedUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        workflow.setAssignedTo(user);
        workflow.setRemarks(remarks);

        // Advance to next stage based on business rules: PROCUREMENT -> LEGAL -> FINANCE -> APPROVED
        if (workflow.getCurrentStage() == WorkflowStage.PROCUREMENT_REVIEW) {
            workflow.setCurrentStage(WorkflowStage.LEGAL_REVIEW);
            workflow.setStageStatus(StageStatus.PENDING);
        } else if (workflow.getCurrentStage() == WorkflowStage.LEGAL_REVIEW) {
            workflow.setCurrentStage(WorkflowStage.FINANCE_REVIEW);
            workflow.setStageStatus(StageStatus.PENDING);
        } else if (workflow.getCurrentStage() == WorkflowStage.FINANCE_REVIEW) {
            workflow.setCurrentStage(WorkflowStage.COMPLETED);
            workflow.setStageStatus(StageStatus.APPROVED);

            Vendor vendor = workflow.getVendor();
            vendor.setStatus(VendorStatus.APPROVED);
            vendorRepository.save(vendor);
        }
        
        return workflowRepository.save(workflow);
    }

    @Override
    public VendorOnboardingWorkflow rejectStage(Long workflowId, Long assignedUserId, String remarks) {
        VendorOnboardingWorkflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new ResourceNotFoundException("Workflow not found"));

        User user = userRepository.findById(assignedUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        workflow.setAssignedTo(user);
        workflow.setRemarks(remarks);
        workflow.setStageStatus(StageStatus.REJECTED);

        Vendor vendor = workflow.getVendor();
        vendor.setStatus(VendorStatus.REJECTED);
        vendorRepository.save(vendor);

        return workflowRepository.save(workflow);
    }
}
