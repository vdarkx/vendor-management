package com.vendor.dto.workflow;

import com.vendor.entity.enums.StageStatus;
import com.vendor.entity.enums.WorkflowStage;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class WorkflowResponse {
    private Long id;
    private Long vendorId;
    private WorkflowStage currentStage;
    private StageStatus stageStatus;
    private Long assignedToId;
    private String remarks;
}
