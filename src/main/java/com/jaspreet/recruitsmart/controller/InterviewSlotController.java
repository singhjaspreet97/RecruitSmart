package com.jaspreet.recruitsmart.controller;

import com.jaspreet.recruitsmart.model.dto.CreateSlotRequest;
import com.jaspreet.recruitsmart.model.dto.SlotResponse;
import com.jaspreet.recruitsmart.model.entity.InterviewSlot;
import com.jaspreet.recruitsmart.service.InterviewSlotService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class InterviewSlotController {

    private final InterviewSlotService slotService;

    public InterviewSlotController(InterviewSlotService slotService) {
        this.slotService = slotService;
    }

    @PostMapping
    public InterviewSlot createSlot(@Valid @RequestBody CreateSlotRequest request) {
        return slotService.createSlot(request);
    }

    @GetMapping("/{interviewId}")
    public List<InterviewSlot> getSlots(@PathVariable String interviewId) {
        return slotService.getSlotsForInterview(interviewId);
    }

    @GetMapping("/{interviewId}/timezone")
    public List<SlotResponse> getSlotsWithTimezone(
            @PathVariable String interviewId,
            @RequestParam String timezone
    ) {
        return slotService.getSlotsForInterviewWithTimezone(interviewId, timezone);
    }

}