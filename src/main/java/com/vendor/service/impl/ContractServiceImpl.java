package com.vendor.service.impl;

import com.vendor.dto.contract.ContractApprovalRequest;
import com.vendor.dto.contract.ContractCreateRequest;
import com.vendor.dto.contract.ContractRenewRequest;
import com.vendor.dto.contract.ContractResponse;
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
import com.vendor.mapper.EntityDtoMapper;
import com.vendor.repository.ContractApprovalRepository;
import com.vendor.repository.ContractRenewalLogRepository;
import com.vendor.repository.ContractRepository;
import com.vendor.repository.UserRepository;
import com.vendor.repository.VendorRepository;
import com.vendor.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final ContractApprovalRepository approvalRepository;
    private final ContractRenewalLogRepository renewalLogRepository;
    private final VendorRepository vendorRepository;
    private final UserRepository userRepository;
    private final EntityDtoMapper mapper;

    @Override
    public ContractResponse createContract(ContractCreateRequest request) {
        Vendor vendor = vendorRepository.findById(request.getVendorId())
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));

        if (vendor.getStatus() == VendorStatus.BLACKLISTED) {
            throw new BusinessLogicException("Blacklisted vendors cannot create contracts");
        }
        if (vendor.getStatus() != VendorStatus.APPROVED) {
            throw new BusinessLogicException("Only APPROVED vendors can create contracts");
        }

        if (request.getValue().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessLogicException("Contract value must be greater than 0");
        }

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new BusinessLogicException("endDate must be after startDate");
        }

        Contract contract = Contract.builder()
                .vendor(vendor)
                .contractNumber(request.getContractNumber())
                .contractType(request.getContractType())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .renewalType(request.getRenewalType())
                .value(request.getValue())
                .status(ContractStatus.DRAFT)
                .build();

        return mapper.toContractResponse(contractRepository.save(contract));
    }

    @Override
    public ContractResponse approveContract(Long contractId, ContractApprovalRequest request) {
        Contract contract = getContract(contractId);
        User approver = userRepository.findById(request.getApprovedById())
                .orElseThrow(() -> new ResourceNotFoundException("Approver not found"));

        BigDecimal tenLakhs = new BigDecimal("1000000");
        if (contract.getValue().compareTo(tenLakhs) > 0 && approver.getRole() != Role.FINANCE) {
            throw new BusinessLogicException("Contracts over 10L require FINANCE approval");
        }

        ContractApproval approval = ContractApproval.builder()
                .contract(contract)
                .approvedBy(approver)
                .approvalLevel(request.getApprovalLevel())
                .status(ApprovalStatus.APPROVED)
                .remarks(request.getRemarks())
                .approvedAt(LocalDateTime.now())
                .build();
        approvalRepository.save(approval);

        contract.setStatus(ContractStatus.PENDING_APPROVAL);
        return mapper.toContractResponse(contractRepository.save(contract));
    }

    @Override
    public ContractResponse activateContract(Long contractId) {
        Contract contract = getContract(contractId);
        if (approvalRepository.findByContractId(contractId).isEmpty()) {
            throw new BusinessLogicException("Contract must be approved before ACTIVE");
        }
        contract.setStatus(ContractStatus.ACTIVE);
        return mapper.toContractResponse(contractRepository.save(contract));
    }

    @Override
    public ContractResponse renewContract(Long contractId, ContractRenewRequest request) {
        Contract contract = getContract(contractId);
        LocalDate newEndDate = request.getNewEndDate();
        if (newEndDate.isBefore(contract.getEndDate())) {
            throw new BusinessLogicException("Renewed end date cannot be before current end date");
        }
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(contract.getEndDate(), newEndDate);
        if (daysBetween > 5 * 365L) {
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
        return mapper.toContractResponse(contractRepository.save(contract));
    }

    @Override
    public ContractResponse terminateContract(Long contractId) {
        Contract contract = getContract(contractId);
        contract.setStatus(ContractStatus.TERMINATED);
        return mapper.toContractResponse(contractRepository.save(contract));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ContractResponse> getContracts(int page, int size, String sortBy, String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Page<Contract> result = contractRepository.findAll(PageRequest.of(page, size, sort));
        return new PageImpl<>(
                result.getContent().stream().map(mapper::toContractResponse).collect(Collectors.toList()),
                result.getPageable(),
                result.getTotalElements()
        );
    }

    private Contract getContract(Long id) {
        return contractRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));
    }
}
