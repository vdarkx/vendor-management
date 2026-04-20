package com.vendor.controller;

import com.vendor.dto.document.DocumentResponse;
import com.vendor.dto.document.DocumentUploadRequest;
import com.vendor.dto.document.DocumentVerifyRequest;
import com.vendor.service.VendorDocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor-documents")
@RequiredArgsConstructor
public class VendorDocumentController {

    private final VendorDocumentService documentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('VENDOR','ADMIN')")
    public ResponseEntity<DocumentResponse> uploadDocument(@Valid @RequestBody DocumentUploadRequest request) {
        return ResponseEntity.ok(documentService.uploadDocument(request));
    }

    @PutMapping("/{id}/verify")
    @PreAuthorize("hasAnyRole('PROCUREMENT','LEGAL','FINANCE','ADMIN')")
    public ResponseEntity<DocumentResponse> verifyDocument(
            @PathVariable Long id,
            @Valid @RequestBody DocumentVerifyRequest request) {
        return ResponseEntity.ok(documentService.verifyDocument(id, request));
    }
}
