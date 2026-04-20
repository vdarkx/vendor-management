package com.vendor.dto.document;

import com.vendor.entity.enums.VerificationStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
public class DocumentResponse {
    private Long id;
    private Long vendorId;
    private String documentType;
    private String documentUrl;
    private VerificationStatus verificationStatus;
    private Long verifiedById;
    private LocalDateTime verifiedAt;
    private LocalDate expiryDate;
}
