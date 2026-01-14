package com.jaspreet.recruitsmart.service;

import com.jaspreet.recruitsmart.model.entity.Booking;
import com.jaspreet.recruitsmart.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getBookingsByInterview(String interviewId) {
        return bookingRepository.findByInterviewId(interviewId);
    }
}
