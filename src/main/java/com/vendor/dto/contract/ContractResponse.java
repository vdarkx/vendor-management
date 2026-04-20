package com.vendor.dto.contract;

import com.vendor.entity.enums.ContractStatus;
import com.vendor.entity.enums.RenewalType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
public class ContractResponse {
    private Long id;
    private Long vendorId;
    private String contractNumber;
    private String contractType;
    private LocalDate startDate;
    private LocalDate endDate;
    private RenewalType renewalType;
    private BigDecimal value;
    private ContractStatus status;
}
