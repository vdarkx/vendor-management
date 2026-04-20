package com.vendor.service.impl;

import com.vendor.dto.performance.PerformanceCreateRequest;
import com.vendor.dto.performance.PerformanceResponse;
import com.vendor.entity.User;
import com.vendor.entity.Vendor;
import com.vendor.entity.VendorPerformanceLog;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.mapper.EntityDtoMapper;
import com.vendor.repository.UserRepository;
import com.vendor.repository.VendorPerformanceLogRepository;
import com.vendor.repository.VendorRepository;
import com.vendor.service.VendorPerformanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class VendorPerformanceServiceImpl implements VendorPerformanceService {
    private final VendorPerformanceLogRepository performanceLogRepository;
    private final VendorRepository vendorRepository;
    private final UserRepository userRepository;
    private final EntityDtoMapper mapper;

    @Override
    public PerformanceResponse addPerformanceLog(PerformanceCreateRequest request) {
        Vendor vendor = vendorRepository.findById(request.getVendorId())
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));
        User evaluator = userRepository.findById(request.getEvaluatedById())
                .orElseThrow(() -> new ResourceNotFoundException("Evaluator not found"));

        VendorPerformanceLog log = VendorPerformanceLog.builder()
                .vendor(vendor)
                .evaluatedBy(evaluator)
                .metric(request.getMetric())
                .score(request.getScore())
                .evaluationDate(LocalDateTime.now())
                .build();

        VendorPerformanceLog saved = performanceLogRepository.save(log);
        // Low score does not block save; response includes reviewRequired=true.
        return mapper.toPerformanceResponse(saved);
    }
}
