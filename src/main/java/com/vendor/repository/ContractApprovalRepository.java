package com.vendor.repository;

import com.vendor.entity.ContractApproval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractApprovalRepository extends JpaRepository<ContractApproval, Long> {
    List<ContractApproval> findByContractId(Long contractId);
}
