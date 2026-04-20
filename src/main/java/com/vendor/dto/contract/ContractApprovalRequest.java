package com.vendor.dto.contract;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContractApprovalRequest {
    @NotNull
    private Long approvedById;
    @NotNull
    private Integer approvalLevel;
    private String remarks;
}
