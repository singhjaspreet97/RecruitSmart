package com.jaspreet.recruitsmart.repository;

import com.jaspreet.recruitsmart.model.entity.InterviewSlot;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class SlotRepository {

    private final Map<String, List<InterviewSlot>> slotStore = new HashMap<>();

    public InterviewSlot save(InterviewSlot slot) {
        slotStore
                .computeIfAbsent(slot.getInterviewId(), k -> new ArrayList<>())
                .add(slot);
        return slot;
    }

    public List<InterviewSlot> findByInterviewId(String interviewId) {
        return slotStore.getOrDefault(interviewId, new ArrayList<>());
    }

    public Optional<InterviewSlot> findSlot(String interviewId, String slotId) {
        return findByInterviewId(interviewId)
                .stream()
                .filter(s -> s.getSlotId().equals(slotId))
                .findFirst();
    }
}
