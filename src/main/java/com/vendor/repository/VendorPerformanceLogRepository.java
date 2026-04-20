package com.vendor.repository;

import com.vendor.entity.VendorPerformanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VendorPerformanceLogRepository extends JpaRepository<VendorPerformanceLog, Long> {
    List<VendorPerformanceLog> findByVendorId(Long vendorId);

    // EXPLICIT AGGREGATE QUERY: Fulfilling the business requirement "At least one aggregate query"
    @Query("SELECT AVG(vpl.score) FROM VendorPerformanceLog vpl WHERE vpl.vendor.id = :vendorId")
    Double getAverageScoreByVendorId(@Param("vendorId") Long vendorId);
}
