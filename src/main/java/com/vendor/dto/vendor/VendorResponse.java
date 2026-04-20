package com.vendor.dto.vendor;

import com.vendor.entity.enums.VendorStatus;
import com.vendor.entity.enums.VendorType;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VendorResponse {
    private Long id;
    private String companyName;
    private String registrationNumber;
    private String panNumber;
    private String gstNumber;
    private VendorType vendorType;
    private String category;
    private String address;
    private String phone;
    private String email;
    private VendorStatus status;
}
