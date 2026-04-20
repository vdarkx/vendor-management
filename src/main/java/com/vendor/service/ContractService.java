package com.vendor.service;

import com.vendor.dto.contract.ContractApprovalRequest;
import com.vendor.dto.contract.ContractCreateRequest;
import com.vendor.dto.contract.ContractRenewRequest;
import com.vendor.dto.contract.ContractResponse;
import org.springframework.data.domain.Page;

public interface ContractService {
    ContractResponse createContract(ContractCreateRequest request);
    ContractResponse approveContract(Long contractId, ContractApprovalRequest request);
    ContractResponse activateContract(Long contractId);
    ContractResponse renewContract(Long contractId, ContractRenewRequest request);
    ContractResponse terminateContract(Long contractId);
    Page<ContractResponse> getContracts(int page, int size, String sortBy, String direction);
}
