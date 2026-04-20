package com.vendor.service.impl;

import com.vendor.entity.User;
import com.vendor.entity.Vendor;
import com.vendor.entity.VendorDocument;
import com.vendor.entity.enums.VerificationStatus;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.repository.UserRepository;
import com.vendor.repository.VendorDocumentRepository;
import com.vendor.repository.VendorRepository;
import com.vendor.service.VendorDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class VendorDocumentServiceImpl implements VendorDocumentService {

    private final VendorDocumentRepository documentRepository;
    private final VendorRepository vendorRepository;
    private final UserRepository userRepository;

    @Override
    public VendorDocument uploadDocument(Long vendorId, VendorDocument document) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));
        
        document.setVendor(vendor);
        document.setVerificationStatus(VerificationStatus.PENDING);
        
        return documentRepository.save(document);
    }

    @Override
    public VendorDocument verifyDocument(Long documentId, Long verifiedById, VerificationStatus status) {
        VendorDocument document = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found"));
                
        User verifiedBy = userRepository.findById(verifiedById)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        document.setVerificationStatus(status);
        document.setVerifiedBy(verifiedBy);
        document.setVerifiedAt(LocalDateTime.now());
        
        return documentRepository.save(document);
    }
}
