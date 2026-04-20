package com.vendor.controller;

import com.vendor.entity.VendorDocument;
import com.vendor.service.VendorDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor-documents")
@RequiredArgsConstructor
public class VendorDocumentController {

    private final VendorDocumentService documentService;

    @PostMapping
    public ResponseEntity<VendorDocument> uploadDocument(@RequestBody VendorDocument document) {
        Long vendorId = document.getVendor() != null ? document.getVendor().getId() : null;
        return ResponseEntity.ok(documentService.uploadDocument(vendorId, document));
    }

    @PutMapping("/{id}/verify")
    public ResponseEntity<VendorDocument> verifyDocument(
            @PathVariable Long id, 
            @RequestBody VendorDocument document) {
        Long verifiedById = document.getVerifiedBy() != null ? document.getVerifiedBy().getId() : null;
        return ResponseEntity.ok(documentService.verifyDocument(id, verifiedById, document.getVerificationStatus()));
    }
}
