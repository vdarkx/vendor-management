package com.vendor.service.impl;

import com.vendor.dto.workflow.WorkflowActionRequest;
import com.vendor.dto.workflow.WorkflowResponse;
import com.vendor.entity.User;
import com.vendor.entity.Vendor;
import com.vendor.entity.VendorOnboardingWorkflow;
import com.vendor.entity.enums.Role;
import com.vendor.entity.enums.StageStatus;
import com.vendor.entity.enums.VendorStatus;
import com.vendor.entity.enums.WorkflowStage;
import com.vendor.exception.BusinessLogicException;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.mapper.EntityDtoMapper;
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
    private final EntityDtoMapper mapper;

    @Override
    public WorkflowResponse initiateWorkflow(Vendor vendor) {
        VendorOnboardingWorkflow workflow = VendorOnboardingWorkflow.builder()
                .vendor(vendor)
                .currentStage(WorkflowStage.PROCUREMENT_REVIEW)
                .stageStatus(StageStatus.PENDING)
                .build();
        return mapper.toWorkflowResponse(workflowRepository.save(workflow));
    }

    @Override
    public WorkflowResponse approveStage(Long workflowId, WorkflowActionRequest request) {
        VendorOnboardingWorkflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new ResourceNotFoundException("Workflow not found"));

        User user = userRepository.findById(request.getAssignedUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        validateRoleForStage(workflow.getCurrentStage(), user.getRole());
        workflow.setAssignedTo(user);
        workflow.setRemarks(request.getRemarks());
        workflow.setStageStatus(StageStatus.APPROVED);

        if (workflow.getCurrentStage() == WorkflowStage.PROCUREMENT_REVIEW) {
            workflow.setCurrentStage(WorkflowStage.LEGAL_REVIEW);
        } else if (workflow.getCurrentStage() == WorkflowStage.LEGAL_REVIEW) {
            workflow.setCurrentStage(WorkflowStage.FINANCE_REVIEW);
        } else if (workflow.getCurrentStage() == WorkflowStage.FINANCE_REVIEW) {
            workflow.setCurrentStage(WorkflowStage.COMPLETED);
            Vendor vendor = workflow.getVendor();
            vendor.setStatus(VendorStatus.APPROVED);
            vendorRepository.save(vendor);
        }
        if (workflow.getCurrentStage() != WorkflowStage.COMPLETED) {
            workflow.setStageStatus(StageStatus.PENDING);
        }
        
        return mapper.toWorkflowResponse(workflowRepository.save(workflow));
    }

    @Override
    public WorkflowResponse rejectStage(Long workflowId, WorkflowActionRequest request) {
        VendorOnboardingWorkflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new ResourceNotFoundException("Workflow not found"));

        User user = userRepository.findById(request.getAssignedUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        validateRoleForStage(workflow.getCurrentStage(), user.getRole());
        workflow.setAssignedTo(user);
        workflow.setRemarks(request.getRemarks());
        workflow.setStageStatus(StageStatus.REJECTED);

        Vendor vendor = workflow.getVendor();
        vendor.setStatus(VendorStatus.REJECTED);
        vendorRepository.save(vendor);

        return mapper.toWorkflowResponse(workflowRepository.save(workflow));
    }

    private void validateRoleForStage(WorkflowStage stage, Role role) {
        boolean valid = (stage == WorkflowStage.PROCUREMENT_REVIEW && role == Role.PROCUREMENT)
                || (stage == WorkflowStage.LEGAL_REVIEW && role == Role.LEGAL)
                || (stage == WorkflowStage.FINANCE_REVIEW && role == Role.FINANCE);
        if (!valid) {
            throw new BusinessLogicException("User role is not allowed to approve/reject current stage");
        }
    }
}
