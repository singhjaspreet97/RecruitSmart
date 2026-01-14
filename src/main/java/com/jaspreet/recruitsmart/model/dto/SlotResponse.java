package com.jaspreet.recruitsmart.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SlotResponse {

    private String slotId;

    // UTC
    private String startTimeUtc;
    private String endTimeUtc;

    // Local (user timezone)
    private String startTimeLocal;
    private String endTimeLocal;

    private String timezone;
    private boolean booked;
}
