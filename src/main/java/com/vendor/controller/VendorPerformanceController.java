package com.vendor.controller;

import com.vendor.entity.VendorPerformanceLog;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor-performance")
public class VendorPerformanceController {

    @PostMapping
    public ResponseEntity<VendorPerformanceLog> addPerformanceLog(@RequestBody VendorPerformanceLog log) {
        // Return dummy response until service layer is requested
        return ResponseEntity.ok(log);
    }
}
