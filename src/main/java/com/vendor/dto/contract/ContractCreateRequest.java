package com.vendor.dto.contract;

import com.vendor.entity.enums.RenewalType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ContractCreateRequest {
    @NotNull
    private Long vendorId;

    @NotBlank
    private String contractNumber;

    @NotBlank
    private String contractType;

    @NotNull
    private LocalDate startDate;

    @NotNull
    @Future
    private LocalDate endDate;

    private RenewalType renewalType;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal value;
}
