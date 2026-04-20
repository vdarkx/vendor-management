package com.vendor.service;

import com.vendor.dto.workflow.WorkflowActionRequest;
import com.vendor.dto.workflow.WorkflowResponse;
import com.vendor.entity.Vendor;

public interface VendorOnboardingWorkflowService {
    WorkflowResponse initiateWorkflow(Vendor vendor);
    WorkflowResponse approveStage(Long workflowId, WorkflowActionRequest request);
    WorkflowResponse rejectStage(Long workflowId, WorkflowActionRequest request);
}
