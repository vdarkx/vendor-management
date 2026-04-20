package com.vendor.dto.contract;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ContractRenewRequest {
    @NotNull
    @Future
    private LocalDate newEndDate;
}
