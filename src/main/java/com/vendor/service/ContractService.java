package com.vendor.service;

import com.vendor.entity.Contract;

import java.time.LocalDate;

public interface ContractService {
    Contract createContract(Long vendorId, Contract contract);
    Contract approveContract(Long contractId, Long approvedById, Integer approvalLevel, String remarks);
    Contract activateContract(Long contractId);
    Contract renewContract(Long contractId, LocalDate newEndDate);
    Contract terminateContract(Long contractId);
}
