package com.vendor.dto.document;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class DocumentUploadRequest {
    @NotNull
    private Long vendorId;

    @NotBlank
    private String documentType;

    @NotBlank
    private String documentUrl;

    @Max(value = 10485760, message = "File size must not exceed 10 MB")
    private Long fileSizeBytes;

    private LocalDate expiryDate;
}
