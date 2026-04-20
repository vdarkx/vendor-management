package com.vendor.service.impl;

import com.vendor.entity.Contract;
import com.vendor.entity.ContractApproval;
import com.vendor.entity.ContractRenewalLog;
import com.vendor.entity.User;
import com.vendor.entity.Vendor;
import com.vendor.entity.enums.ApprovalStatus;
import com.vendor.entity.enums.ContractStatus;
import com.vendor.entity.enums.Role;
import com.vendor.entity.enums.VendorStatus;
import com.vendor.exception.BusinessLogicException;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.repository.ContractApprovalRepository;
import com.vendor.repository.ContractRenewalLogRepository;
import com.vendor.repository.ContractRepository;
import com.vendor.repository.UserRepository;
import com.vendor.repository.VendorRepository;
import com.vendor.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final ContractApprovalRepository approvalRepository;
    private final ContractRenewalLogRepository renewalLogRepository;
    private final VendorRepository vendorRepository;
    private final UserRepository userRepository;

    @Override
    public Contract createContract(Long vendorId, Contract contract) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));

        if (vendor.getStatus() != VendorStatus.APPROVED) {
            throw new BusinessLogicException("Only APPROVED vendors can create contracts");
        }

        if (vendor.getStatus() == VendorStatus.BLACKLISTED) {
            throw new BusinessLogicException("Blacklisted vendors cannot create contracts");
        }

        if (contract.getValue().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessLogicException("Contract value must be greater than 0");
        }

        if (contract.getEndDate() != null && contract.getStartDate() != null &&
                contract.getEndDate().isBefore(contract.getStartDate())) {
            throw new BusinessLogicException("endDate must be after startDate");
        }

        contract.setVendor(vendor);
        contract.setStatus(ContractStatus.DRAFT);
        
        return contractRepository.save(contract);
    }

    @Override
    public Contract approveContract(Long contractId, Long approvedById, Integer approvalLevel, String remarks) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

        User approver = userRepository.findById(approvedById)
                .orElseThrow(() -> new ResourceNotFoundException("Approver not found"));

        // Business Rule: Contract value > 10L requires finance approval
        BigDecimal tenLakhs = new BigDecimal("1000000");
        if (contract.getValue().compareTo(tenLakhs) > 0 && approver.getRole() != Role.FINANCE) {
            throw new BusinessLogicException("Contracts over 10L require FINANCE approval");
        }

        ContractApproval approval = ContractApproval.builder()
                .contract(contract)
                .approvedBy(approver)
                .approvalLevel(approvalLevel)
                .status(ApprovalStatus.APPROVED)
                .remarks(remarks)
                .approvedAt(LocalDateTime.now())
                .build();

        approvalRepository.save(approval);

        contract.setStatus(ContractStatus.PENDING_APPROVAL);
        // Assuming single approval is sufficient for activation to next state...
        // If multiple levels exist, logic would check all approvals. Let's simplfy for this step.
        contract.setStatus(ContractStatus.ACTIVE); // Auto activate for now, or allow activate API

        return contractRepository.save(contract);
    }

    @Override
    public Contract activateContract(Long contractId) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

        if (!approvalRepository.findByContractId(contractId).isEmpty()) {
             // Basic Check: Contract must be approved before ACTIVE
            contract.setStatus(ContractStatus.ACTIVE);
            return contractRepository.save(contract);
        } else {
             throw new BusinessLogicException("Contract must be approved before ACTIVE");
        }
    }

    @Override
    public Contract renewContract(Long contractId, LocalDate newEndDate) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));
        
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(contract.getEndDate(), newEndDate);
        if (daysBetween > 5 * 365) {
            throw new BusinessLogicException("Renewal cannot exceed 5 years");
        }

        ContractRenewalLog log = ContractRenewalLog.builder()
                .contract(contract)
                .renewalDate(LocalDateTime.now())
                .oldEndDate(contract.getEndDate())
                .newEndDate(newEndDate)
                .build();
        renewalLogRepository.save(log);

        contract.setEndDate(newEndDate);
        if (contract.getStatus() == ContractStatus.EXPIRED || contract.getStatus() == ContractStatus.EXPIRING) {
            contract.setStatus(ContractStatus.ACTIVE);
        }

        return contractRepository.save(contract);
    }

    @Override
    public Contract terminateContract(Long contractId) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));
        
        contract.setStatus(ContractStatus.TERMINATED);
        return contractRepository.save(contract);
    }
}
