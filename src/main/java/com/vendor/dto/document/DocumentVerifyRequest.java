package com.vendor.dto.document;

import com.vendor.entity.enums.VerificationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentVerifyRequest {
    @NotNull
    private Long verifiedById;
    @NotNull
    private VerificationStatus status;
}
