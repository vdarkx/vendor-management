package com.vendor.dto.performance;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PerformanceCreateRequest {
    @NotNull
    private Long vendorId;
    @NotNull
    private Long evaluatedById;
    @NotBlank
    private String metric;
    @NotNull
    @Min(1)
    @Max(10)
    private Double score;
}
