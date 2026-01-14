package com.jaspreet.recruitsmart.service;

import com.jaspreet.recruitsmart.model.dto.CreateBookingRequest;
import com.jaspreet.recruitsmart.model.dto.CreateSlotRequest;
import com.jaspreet.recruitsmart.model.dto.SlotResponse;
import com.jaspreet.recruitsmart.model.entity.Booking;
import com.jaspreet.recruitsmart.model.entity.InterviewSlot;
import com.jaspreet.recruitsmart.model.entity.Interview;
import com.jaspreet.recruitsmart.model.enums.InterviewStatus;
import com.jaspreet.recruitsmart.repository.BookingRepository;
import com.jaspreet.recruitsmart.repository.InterviewRepository;
import com.jaspreet.recruitsmart.repository.SlotRepository;
import com.jaspreet.recruitsmart.exception.InvalidInterviewStateException;
import com.jaspreet.recruitsmart.util.TimezoneUtil;
import java.time.format.DateTimeFormatter;
import com.jaspreet.recruitsmart.exception.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class InterviewSlotService {

    private final SlotRepository slotRepository;
    private final InterviewRepository interviewRepository;
    private final BookingRepository bookingRepository;

    public InterviewSlotService(
            SlotRepository slotRepository,
            InterviewRepository interviewRepository,
            BookingRepository bookingRepository
    ) {
        this.slotRepository = slotRepository;
        this.interviewRepository = interviewRepository;
        this.bookingRepository = bookingRepository;
    }

    public InterviewSlot createSlot(CreateSlotRequest request) {

        // 1️⃣ Fetch interview
        Interview interview = interviewRepository.findById(request.getInterviewId())
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found"));

        // 2️⃣ Validate interview state
        if (interview.getStatus() == InterviewStatus.CANCELLED ||
                interview.getStatus() == InterviewStatus.COMPLETED) {
            throw new InvalidInterviewStateException(
                    "Cannot add slots to a closed interview"
            );
        }

        // 3️⃣ Update interview status
        interview.setStatus(InterviewStatus.SLOTS_OPEN);
        interviewRepository.save(interview);

        // 4️⃣ Create slot
        InterviewSlot slot = InterviewSlot.builder()
                .slotId(UUID.randomUUID().toString())
                .interviewId(request.getInterviewId())
                .startTimeUtc(Instant.parse(request.getStartTimeUtc()))
                .endTimeUtc(Instant.parse(request.getEndTimeUtc()))
                .booked(false)
                .build();

        // 5️⃣ Save slot
        return slotRepository.save(slot);
    }

    public List<InterviewSlot> getSlotsForInterview(String interviewId) {
        return slotRepository.findByInterviewId(interviewId);
    }

    public List<SlotResponse> getSlotsForInterviewWithTimezone(
            String interviewId,
            String timezone
    ) {
        List<InterviewSlot> slots = slotRepository.findByInterviewId(interviewId);

        return slots.stream()
                .map(slot -> SlotResponse.builder()
                        .slotId(slot.getSlotId())
                        .startTimeUtc(slot.getStartTimeUtc().toString())
                        .endTimeUtc(slot.getEndTimeUtc().toString())
                        .startTimeLocal(
                                TimezoneUtil.convertUtcToZone(
                                        slot.getStartTimeUtc(),
                                        timezone
                                ).toString()
                        )
                        .endTimeLocal(
                                TimezoneUtil.convertUtcToZone(
                                        slot.getEndTimeUtc(),
                                        timezone
                                ).toString()
                        )
                        .timezone(timezone)
                        .booked(slot.isBooked())
                        .build()
                )
                .toList();
    }

    public Booking bookSlot(CreateBookingRequest request) {

        // 1️⃣ Fetch slot
        InterviewSlot slot = slotRepository
                .findSlot(request.getInterviewId(), request.getSlotId())
                .orElseThrow(() -> new SlotNotFoundException("Slot not found"));

        // 2️⃣ Prevent double booking
        if (slot.isBooked()) {
            throw new SlotAlreadyBookedException("Slot already booked");
        }

        // 3️⃣ Fetch interview
        Interview interview = interviewRepository.findById(request.getInterviewId())
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found"));

        // 4️⃣ Validate interview state
        if (interview.getStatus() == InterviewStatus.CANCELLED ||
                interview.getStatus() == InterviewStatus.COMPLETED) {
            throw new InvalidInterviewStateException(
                    "Interview not available for booking"
            );
        }

        // 5️⃣ Update interview status
        interview.setStatus(InterviewStatus.SLOT_BOOKED);
        interviewRepository.save(interview);

        // 6️⃣ Mark slot as booked
        slot.setBooked(true);
        slotRepository.save(slot);

        // 7️⃣ Create booking
        Booking booking = Booking.builder()
                .bookingId(UUID.randomUUID().toString())
                .interviewId(request.getInterviewId())
                .slotId(request.getSlotId())
                .candidateId(request.getCandidateId())
                .bookedAt(Instant.now())
                .build();

        // 8️⃣ Save booking
        return bookingRepository.save(booking);
    }
}

