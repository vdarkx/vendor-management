package com.vendor.service.impl;

import com.vendor.dto.vendor.VendorCreateRequest;
import com.vendor.dto.vendor.VendorResponse;
import com.vendor.entity.Vendor;
import com.vendor.entity.enums.VendorStatus;
import com.vendor.exception.BusinessLogicException;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.mapper.EntityDtoMapper;
import com.vendor.repository.VendorRepository;
import com.vendor.service.VendorOnboardingWorkflowService;
import com.vendor.service.VendorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class VendorServiceImpl implements VendorService {

    private final VendorRepository vendorRepository;
    private final VendorOnboardingWorkflowService workflowService;
    private final EntityDtoMapper mapper;

    @Override
    public VendorResponse registerVendor(VendorCreateRequest request) {
        if (vendorRepository.findByRegistrationNumber(request.getRegistrationNumber()).isPresent()) {
            throw new BusinessLogicException("Vendor with this registration number already exists.");
        }
        if (vendorRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BusinessLogicException("Vendor with this email already exists.");
        }
        if (vendorRepository.findByPanNumber(request.getPanNumber()).isPresent()) {
            throw new BusinessLogicException("Vendor with this PAN already exists.");
        }
        if (vendorRepository.findByGstNumber(request.getGstNumber()).isPresent()) {
            throw new BusinessLogicException("Vendor with this GST already exists.");
        }

        Vendor vendor = Vendor.builder()
                .companyName(request.getCompanyName())
                .registrationNumber(request.getRegistrationNumber())
                .panNumber(request.getPanNumber())
                .gstNumber(request.getGstNumber())
                .vendorType(request.getVendorType())
                .category(request.getCategory())
                .address(request.getAddress())
                .phone(request.getPhone())
                .email(request.getEmail())
                .build();

        vendor.setStatus(VendorStatus.REGISTERED);
        Vendor savedVendor = vendorRepository.save(vendor);
        workflowService.initiateWorkflow(savedVendor);
        return mapper.toVendorResponse(savedVendor);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VendorResponse> getAllVendors(int page, int size, String sortBy, String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Page<Vendor> result = vendorRepository.findAll(PageRequest.of(page, size, sort));
        return new PageImpl<>(
                result.getContent().stream().map(mapper::toVendorResponse).collect(Collectors.toList()),
                result.getPageable(),
                result.getTotalElements()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public VendorResponse getVendorById(Long id) {
        return mapper.toVendorResponse(getEntityById(id));
    }

    @Override
    public VendorResponse updateVendorStatus(Long vendorId, VendorStatus status) {
        Vendor vendor = getEntityById(vendorId);
        vendor.setStatus(status);
        return mapper.toVendorResponse(vendorRepository.save(vendor));
    }

    private Vendor getEntityById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with id: " + id));
    }
}
