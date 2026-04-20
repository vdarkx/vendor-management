package com.vendor.service;

import com.vendor.entity.Vendor;
import com.vendor.entity.VendorOnboardingWorkflow;

public interface VendorOnboardingWorkflowService {
    VendorOnboardingWorkflow initiateWorkflow(Vendor vendor);
    VendorOnboardingWorkflow approveStage(Long workflowId, Long assignedUserId, String remarks);
    VendorOnboardingWorkflow rejectStage(Long workflowId, Long assignedUserId, String remarks);
}
