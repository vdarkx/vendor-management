package com.vendor.repository;

import com.vendor.entity.Vendor;
import com.vendor.entity.enums.VendorStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Long> {
    Optional<Vendor> findByRegistrationNumber(String registrationNumber);
    Optional<Vendor> findByEmail(String email);
    Optional<Vendor> findByPanNumber(String panNumber);
    Optional<Vendor> findByGstNumber(String gstNumber);

    @Query("SELECT v.status, COUNT(v) FROM Vendor v GROUP BY v.status")
    List<Object[]> countByStatus();

    @Query("SELECT v FROM Vendor v LEFT JOIN FETCH v.contracts c WHERE v.status = :status")
    List<Vendor> findVendorsWithContractsByStatus(@Param("status") VendorStatus status);
}
