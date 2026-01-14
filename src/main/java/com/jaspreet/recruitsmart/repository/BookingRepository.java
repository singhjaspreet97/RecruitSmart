package com.jaspreet.recruitsmart.repository;

import com.jaspreet.recruitsmart.model.entity.Booking;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookingRepository {

    private final Map<String, Booking> bookingStore = new HashMap<>();

    public Booking save(Booking booking) {
        bookingStore.put(booking.getBookingId(), booking);
        return booking;
    }

    public Collection<Booking> findAll() {
        return bookingStore.values();
    }

    public List<Booking> findByInterviewId(String interviewId) {
        return bookingStore.values()
                .stream()
                .filter(b -> b.getInterviewId().equals(interviewId))
                .toList();
    }

}
