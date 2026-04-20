package com.vendor.repository;

import com.vendor.entity.VendorOnboardingWorkflow;
import com.vendor.entity.enums.WorkflowStage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VendorOnboardingWorkflowRepository extends JpaRepository<VendorOnboardingWorkflow, Long> {
    Optional<VendorOnboardingWorkflow> findByVendorIdAndCurrentStage(Long vendorId, WorkflowStage stage);
    List<VendorOnboardingWorkflow> findByVendorId(Long vendorId);
}
