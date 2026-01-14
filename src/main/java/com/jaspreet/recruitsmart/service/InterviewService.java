package com.jaspreet.recruitsmart.service;

import com.jaspreet.recruitsmart.exception.InterviewNotFoundException;
import com.jaspreet.recruitsmart.model.dto.CreateInterviewRequest;
import com.jaspreet.recruitsmart.model.entity.Interview;
import com.jaspreet.recruitsmart.model.enums.InterviewPlatform;
import com.jaspreet.recruitsmart.model.enums.InterviewStatus;
import com.jaspreet.recruitsmart.repository.InterviewRepository;
import com.jaspreet.recruitsmart.exception.InvalidInterviewStateException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Collection;
import java.util.UUID;

@Service
public class InterviewService {

    private final InterviewRepository interviewRepository;

    public InterviewService(InterviewRepository interviewRepository) {
        this.interviewRepository = interviewRepository;
    }

    public Collection<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public Interview createInterview(CreateInterviewRequest request) {

        Interview interview = Interview.builder()
                .interviewId(UUID.randomUUID().toString())
                .recruiterId(request.getRecruiterId())
                .interviewType(request.getInterviewType())
                .durationInMinutes(request.getDurationInMinutes())
                .platform(InterviewPlatform.valueOf(request.getPlatform().toUpperCase()))
                .status(InterviewStatus.CREATED)
                .createdAt(Instant.now())
                .build();

        return interviewRepository.save(interview);
    }

    public Interview getInterviewById(String interviewId) {
        return interviewRepository.findById(interviewId)
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found"));
    }

    public Interview completeInterview(String interviewId) {

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found"));

        interview.setStatus(InterviewStatus.COMPLETED);
        return interviewRepository.save(interview);
    }

    public Interview cancelInterview(String interviewId) {

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found"));

        if (interview.getStatus() == InterviewStatus.COMPLETED) {
            throw new InvalidInterviewStateException(
                    "Completed interview cannot be cancelled"
            );
        }
        interview.setStatus(InterviewStatus.CANCELLED);
        return interviewRepository.save(interview);
    }


}