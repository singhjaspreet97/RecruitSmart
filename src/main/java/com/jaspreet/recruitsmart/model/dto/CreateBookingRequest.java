package com.jaspreet.recruitsmart.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateBookingRequest {

    @NotBlank
    private String interviewId;

    @NotBlank
    private String slotId;

    @NotBlank
    private String candidateId;
}