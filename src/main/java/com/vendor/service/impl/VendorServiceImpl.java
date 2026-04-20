package com.vendor.service.impl;

import com.vendor.entity.Vendor;
import com.vendor.entity.enums.VendorStatus;
import com.vendor.exception.BusinessLogicException;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.repository.VendorRepository;
import com.vendor.service.VendorOnboardingWorkflowService;
import com.vendor.service.VendorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class VendorServiceImpl implements VendorService {

    private final VendorRepository vendorRepository;
    private final VendorOnboardingWorkflowService workflowService;

    @Override
    public Vendor registerVendor(Vendor vendor) {
        if (vendorRepository.findByRegistrationNumber(vendor.getRegistrationNumber()).isPresent()) {
            throw new BusinessLogicException("Vendor with this registration number already exists.");
        }
        if (vendorRepository.findByEmail(vendor.getEmail()).isPresent()) {
            throw new BusinessLogicException("Vendor with this email already exists.");
        }
        
        // Business Rule: Vendor registration -> status = REGISTERED
        vendor.setStatus(VendorStatus.REGISTERED);
        Vendor savedVendor = vendorRepository.save(vendor);

        // Initiate workflow
        workflowService.initiateWorkflow(savedVendor);

        return savedVendor;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with id: " + id));
    }

    @Override
    public Vendor updateVendorStatus(Long vendorId, VendorStatus status) {
        Vendor vendor = getVendorById(vendorId);
        vendor.setStatus(status);
        return vendorRepository.save(vendor);
    }
}
