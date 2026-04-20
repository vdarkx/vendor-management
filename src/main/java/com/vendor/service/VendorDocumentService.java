package com.vendor.service;

import com.vendor.entity.VendorDocument;
import com.vendor.entity.enums.VerificationStatus;

public interface VendorDocumentService {
    VendorDocument uploadDocument(Long vendorId, VendorDocument document);
    VendorDocument verifyDocument(Long documentId, Long verifiedById, VerificationStatus status);
}
