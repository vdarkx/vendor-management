package com.vendor.service;

import com.vendor.dto.performance.PerformanceCreateRequest;
import com.vendor.dto.performance.PerformanceResponse;

public interface VendorPerformanceService {
    PerformanceResponse addPerformanceLog(PerformanceCreateRequest request);
}
