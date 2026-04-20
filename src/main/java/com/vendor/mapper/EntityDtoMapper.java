package com.vendor.mapper;

import com.vendor.dto.contract.ContractResponse;
import com.vendor.dto.document.DocumentResponse;
import com.vendor.dto.performance.PerformanceResponse;
import com.vendor.dto.user.UserResponse;
import com.vendor.dto.vendor.VendorResponse;
import com.vendor.dto.workflow.WorkflowResponse;
import com.vendor.entity.*;
import org.springframework.stereotype.Component;

@Component
public class EntityDtoMapper {

    public VendorResponse toVendorResponse(Vendor vendor) {
        return VendorResponse.builder()
                .id(vendor.getId())
                .companyName(vendor.getCompanyName())
                .registrationNumber(vendor.getRegistrationNumber())
                .panNumber(vendor.getPanNumber())
                .gstNumber(vendor.getGstNumber())
                .vendorType(vendor.getVendorType())
                .category(vendor.getCategory())
                .address(vendor.getAddress())
                .phone(vendor.getPhone())
                .email(vendor.getEmail())
                .status(vendor.getStatus())
                .build();
    }

    public ContractResponse toContractResponse(Contract contract) {
        return ContractResponse.builder()
                .id(contract.getId())
                .vendorId(contract.getVendor().getId())
                .contractNumber(contract.getContractNumber())
                .contractType(contract.getContractType())
                .startDate(contract.getStartDate())
                .endDate(contract.getEndDate())
                .renewalType(contract.getRenewalType())
                .value(contract.getValue())
                .status(contract.getStatus())
                .build();
    }

    public WorkflowResponse toWorkflowResponse(VendorOnboardingWorkflow workflow) {
        return WorkflowResponse.builder()
                .id(workflow.getId())
                .vendorId(workflow.getVendor().getId())
                .currentStage(workflow.getCurrentStage())
                .stageStatus(workflow.getStageStatus())
                .assignedToId(workflow.getAssignedTo() != null ? workflow.getAssignedTo().getId() : null)
                .remarks(workflow.getRemarks())
                .build();
    }

    public DocumentResponse toDocumentResponse(VendorDocument document) {
        return DocumentResponse.builder()
                .id(document.getId())
                .vendorId(document.getVendor().getId())
                .documentType(document.getDocumentType())
                .documentUrl(document.getDocumentUrl())
                .verificationStatus(document.getVerificationStatus())
                .verifiedById(document.getVerifiedBy() != null ? document.getVerifiedBy().getId() : null)
                .verifiedAt(document.getVerifiedAt())
                .expiryDate(document.getExpiryDate())
                .build();
    }

    public PerformanceResponse toPerformanceResponse(VendorPerformanceLog log) {
        return PerformanceResponse.builder()
                .id(log.getId())
                .vendorId(log.getVendor().getId())
                .metric(log.getMetric())
                .score(log.getScore())
                .evaluatedById(log.getEvaluatedBy().getId())
                .evaluationDate(log.getEvaluationDate())
                .reviewRequired(log.getScore() < 5)
                .build();
    }

    public UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .department(user.getDepartment())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
