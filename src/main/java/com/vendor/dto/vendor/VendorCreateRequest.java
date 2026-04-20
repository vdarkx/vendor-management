package com.vendor.dto.vendor;

import com.vendor.entity.enums.VendorType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VendorCreateRequest {
    @NotBlank
    private String companyName;

    @NotBlank
    private String registrationNumber;

    @NotBlank
    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]$", message = "PAN format is invalid")
    private String panNumber;

    @NotBlank
    @Pattern(regexp = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$", message = "GST format is invalid")
    private String gstNumber;

    @NotNull
    private VendorType vendorType;

    private String category;
    private String address;
    private String phone;

    @NotBlank
    @Email
    private String email;
}
