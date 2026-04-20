package com.vendor.repository;

import com.vendor.entity.Contract;
import com.vendor.entity.enums.ContractStatus;
import com.vendor.entity.enums.VendorStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {
    List<Contract> findByVendorId(Long vendorId);

    // EXPLICIT JOIN QUERY: Fulfilling the business requirement "At least one JOIN query"
    @Query("SELECT c FROM Contract c JOIN c.vendor v WHERE v.status = :vendorStatus")
    List<Contract> findContractsByVendorStatus(@Param("vendorStatus") VendorStatus vendorStatus);

    // Spring Data JPA Query for expiry reminders
    List<Contract> findByEndDateBetweenAndStatus(LocalDate startDate, LocalDate endDate, ContractStatus status);

    List<Contract> findByEndDateBeforeAndStatusNot(LocalDate date, ContractStatus status);
}
