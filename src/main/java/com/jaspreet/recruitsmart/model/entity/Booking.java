package com.jaspreet.recruitsmart.model.entity;

import lombok.*;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    private String bookingId;
    private String interviewId;
    private String slotId;
    private String candidateId;
    private Instant bookedAt;
}