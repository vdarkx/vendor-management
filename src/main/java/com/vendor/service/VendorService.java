package com.vendor.service;

import com.vendor.entity.Vendor;
import com.vendor.entity.enums.VendorStatus;

import java.util.List;

public interface VendorService {
    Vendor registerVendor(Vendor vendor);
    List<Vendor> getAllVendors();
    Vendor getVendorById(Long id);
    Vendor updateVendorStatus(Long vendorId, VendorStatus status);
}
