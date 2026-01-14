package com.jaspreet.recruitsmart.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateInterviewRequest {

    @NotBlank
    private String recruiterId;

    @NotBlank
    private String interviewType;

    @Min(15)
    private int durationInMinutes;

    @NotBlank
    private String platform;
}