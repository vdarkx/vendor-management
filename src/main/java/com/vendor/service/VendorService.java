package com.vendor.service;

import com.vendor.dto.vendor.VendorCreateRequest;
import com.vendor.dto.vendor.VendorResponse;
import com.vendor.entity.enums.VendorStatus;
import org.springframework.data.domain.Page;

public interface VendorService {
    VendorResponse registerVendor(VendorCreateRequest request);
    Page<VendorResponse> getAllVendors(int page, int size, String sortBy, String direction);
    VendorResponse getVendorById(Long id);
    VendorResponse updateVendorStatus(Long vendorId, VendorStatus status);
}
