package com.vendor.service;

import com.vendor.dto.document.DocumentResponse;
import com.vendor.dto.document.DocumentUploadRequest;
import com.vendor.dto.document.DocumentVerifyRequest;
public interface VendorDocumentService {
    DocumentResponse uploadDocument(DocumentUploadRequest request);
    DocumentResponse verifyDocument(Long documentId, DocumentVerifyRequest request);
}
