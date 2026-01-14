package com.jaspreet.recruitsmart.controller;

import com.jaspreet.recruitsmart.model.dto.CreateBookingRequest;
import com.jaspreet.recruitsmart.model.entity.Booking;
import com.jaspreet.recruitsmart.service.InterviewSlotService;
import com.jaspreet.recruitsmart.service.BookingService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final InterviewSlotService slotService;
    private final BookingService bookingService;

    public BookingController(
            InterviewSlotService slotService,
            BookingService bookingService
    ) {
        this.slotService = slotService;
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking bookSlot(@Valid @RequestBody CreateBookingRequest request) {
        return slotService.bookSlot(request);
    }

    @GetMapping("/interview/{interviewId}")
    public List<Booking> getBookingsByInterview(
            @PathVariable String interviewId
    ) {
        return bookingService.getBookingsByInterview(interviewId);
    }
}
