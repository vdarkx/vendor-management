package com.vendor.controller;

import com.vendor.dto.performance.PerformanceCreateRequest;
import com.vendor.dto.performance.PerformanceResponse;
import com.vendor.service.VendorPerformanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor-performance")
@RequiredArgsConstructor
public class VendorPerformanceController {
    private final VendorPerformanceService performanceService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','PROCUREMENT','FINANCE')")
    public ResponseEntity<PerformanceResponse> addPerformanceLog(@Valid @RequestBody PerformanceCreateRequest request) {
        return ResponseEntity.ok(performanceService.addPerformanceLog(request));
    }
}
