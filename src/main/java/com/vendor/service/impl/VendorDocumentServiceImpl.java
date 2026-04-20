package com.vendor.service.impl;

import com.vendor.dto.document.DocumentResponse;
import com.vendor.dto.document.DocumentUploadRequest;
import com.vendor.dto.document.DocumentVerifyRequest;
import com.vendor.entity.User;
import com.vendor.entity.Vendor;
import com.vendor.entity.VendorDocument;
import com.vendor.entity.enums.VerificationStatus;
import com.vendor.exception.ResourceNotFoundException;
import com.vendor.mapper.EntityDtoMapper;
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
    private final EntityDtoMapper mapper;

    @Override
    public DocumentResponse uploadDocument(DocumentUploadRequest request) {
        Vendor vendor = vendorRepository.findById(request.getVendorId())
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));

        VendorDocument document = VendorDocument.builder()
                .vendor(vendor)
                .documentType(request.getDocumentType())
                .documentUrl(request.getDocumentUrl())
                .expiryDate(request.getExpiryDate())
                .verificationStatus(VerificationStatus.PENDING)
                .build();

        document.setVendor(vendor);
        return mapper.toDocumentResponse(documentRepository.save(document));
    }

    @Override
    public DocumentResponse verifyDocument(Long documentId, DocumentVerifyRequest request) {
        VendorDocument document = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found"));

        User verifiedBy = userRepository.findById(request.getVerifiedById())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        document.setVerificationStatus(request.getStatus());
        document.setVerifiedBy(verifiedBy);
        document.setVerifiedAt(LocalDateTime.now());

        return mapper.toDocumentResponse(documentRepository.save(document));
    }
}
