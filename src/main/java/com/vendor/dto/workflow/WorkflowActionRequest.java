package com.vendor.dto.workflow;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkflowActionRequest {
    @NotNull
    private Long assignedUserId;
    private String remarks;
}
