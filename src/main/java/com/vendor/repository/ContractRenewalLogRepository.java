package com.vendor.repository;

import com.vendor.entity.ContractRenewalLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRenewalLogRepository extends JpaRepository<ContractRenewalLog, Long> {
    List<ContractRenewalLog> findByContractId(Long contractId);
}
