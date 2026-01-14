package com.jaspreet.recruitsmart.model.entity;

import com.jaspreet.recruitsmart.model.enums.InterviewPlatform;
import com.jaspreet.recruitsmart.model.enums.InterviewStatus;
import lombok.*;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Interview {

    private String interviewId;
    private String recruiterId;
    private String interviewType;
    private int durationInMinutes;
    private InterviewPlatform platform;
    private InterviewStatus status;
    private Instant createdAt;
}