package com.jaspreet.recruitsmart.model.entity;

import lombok.*;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterviewSlot {

    private String slotId;
    private String interviewId;
    private Instant startTimeUtc;
    private Instant endTimeUtc;
    private boolean booked;
}