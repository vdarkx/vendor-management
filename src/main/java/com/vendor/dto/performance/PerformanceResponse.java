package com.vendor.dto.performance;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class PerformanceResponse {
    private Long id;
    private Long vendorId;
    private String metric;
    private Double score;
    private Long evaluatedById;
    private LocalDateTime evaluationDate;
    private boolean reviewRequired;
}
