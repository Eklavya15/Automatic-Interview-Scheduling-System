package com.company.interviewsystem.service;

import com.company.interviewsystem.domain.Booking;
import com.company.interviewsystem.domain.InterviewerWeeklyCounter;
import com.company.interviewsystem.domain.Slot;
import com.company.interviewsystem.repository.BookingRepository;
import com.company.interviewsystem.repository.InterviewerWeeklyCounterRepository;
import com.company.interviewsystem.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.List;
import java.util.Optional;

@Service
public class SlotService {

    @Autowired
    public SlotRepository slotRepository;

    @Autowired
    public BookingRepository bookingRepository;

    @Autowired
    public InterviewerWeeklyCounterRepository weeklyCounterRepository;

    /**
     * Cursor-based pagination (lastDate + lastTime as cursor).
     */
    public List<Slot> listSlotsCursor(Long interviewerId, LocalDate lastDate, LocalTime lastTime, int size) {
        if (lastDate == null || lastTime == null) {
            lastDate = LocalDate.of(1970, 1, 1);
            lastTime = LocalTime.of(0, 0);
        }
        return slotRepository.findNextPage(interviewerId, lastDate, lastTime, PageRequest.of(0, size));
    }

    private LocalDate weekStart(LocalDate d) {
        return d.with(DayOfWeek.MONDAY);
    }

    /**
     * Book a slot with pessimistic locks on slot row and weekly counter.
     * Ensures atomicity and prevents race conditions.
     *
     * For weekly cap enforcement, this method assumes the cap is fetched elsewhere.
     * Here a large dummy cap is used as placeholder; replace with real cap lookup if needed.
     */
    @Transactional
    public Booking bookSlot(Long slotId, Long candidateId) {
        Optional<Slot> opt = slotRepository.findByIdForUpdate(slotId);
        if (opt.isEmpty()) {
            throw new IllegalArgumentException("Slot not found");
        }
        Slot slot = opt.get();

        if (slot.getStatus() != Slot.Status.OPEN || slot.getBookedCount() >= slot.getCapacity()) {
            throw new IllegalStateException("Slot is full or closed");
        }

        if (bookingRepository.existsBySlotIdAndCandidateId(slotId, candidateId)) {
            throw new IllegalStateException("Candidate already booked this slot");
        }

        // Weekly counter lock and check
        LocalDate weekStart = weekStart(slot.getSlotDate());
        InterviewerWeeklyCounter counter = weeklyCounterRepository
                .findByInterviewerIdAndWeekStartDateForUpdate(slot.getInterviewerId(), weekStart)
                .orElseGet(() -> InterviewerWeeklyCounter.builder()
                        .interviewerId(slot.getInterviewerId())
                        .weekStartDate(weekStart)
                        .bookedCount(0)
                        .build());

        // Placeholder cap — integrate with availability/interviewer profile to get real cap
        int weeklyCap = 100000;
        if (counter.getBookedCount() >= weeklyCap) {
            throw new IllegalStateException("Interviewer weekly cap reached");
        }

        // Increment counter
        counter.setBookedCount(counter.getBookedCount() + 1);
        weeklyCounterRepository.save(counter);

        // Update slot
        slot.setBookedCount(slot.getBookedCount() + 1);
        if (slot.getBookedCount() >= slot.getCapacity()) slot.setStatus(Slot.Status.FULL);
        slotRepository.save(slot);

        // Create booking
        Booking booking = Booking.builder()
                .slot(slot)
                .candidateId(candidateId)
                .build();
        bookingRepository.save(booking);
        return booking;
    }
}
