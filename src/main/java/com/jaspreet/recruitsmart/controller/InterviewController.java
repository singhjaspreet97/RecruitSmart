package com.jaspreet.recruitsmart.controller;

import com.jaspreet.recruitsmart.model.dto.CreateInterviewRequest;
import com.jaspreet.recruitsmart.model.entity.Interview;
import com.jaspreet.recruitsmart.service.InterviewService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping
    public Interview createInterview(@Valid @RequestBody CreateInterviewRequest request) {
        return interviewService.createInterview(request);
    }

    @GetMapping
    public Collection<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @GetMapping("/{interviewId}")
    public Interview getInterviewById(@PathVariable String interviewId) {
        return interviewService.getInterviewById(interviewId);
    }

    @PostMapping("/{interviewId}/complete")
    public Interview completeInterview(@PathVariable String interviewId) {
        return interviewService.completeInterview(interviewId);
    }

    @PostMapping("/{interviewId}/cancel")
    public Interview cancelInterview(@PathVariable String interviewId) {
        return interviewService.cancelInterview(interviewId);
    }


}