package com.jaspreet.recruitsmart.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateSlotRequest {

    @NotBlank
    private String interviewId;

    // ISO-8601 format in UTC
    // Example: 2026-01-15T14:00:00Z
    @NotBlank
    private String startTimeUtc;

    @NotBlank
    private String endTimeUtc;
}