package com.company.interviewsystem.service;

import com.company.interviewsystem.domain.InterviewerAvailability;
import com.company.interviewsystem.domain.Slot;
import com.company.interviewsystem.repository.InterviewerAvailabilityRepository;
import com.company.interviewsystem.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class SlotGeneratorService {

    @Autowired
    private InterviewerAvailabilityRepository availabilityRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Transactional
    public void generateSlotsForInterviewer(Long interviewerId) {
        LocalDate today = LocalDate.now();
        LocalDate end = today.plusDays(13);

        List<InterviewerAvailability> availabilities =
                availabilityRepository.findByInterviewerIdAndActive(interviewerId, true);

        for (InterviewerAvailability av : availabilities) {
            for (LocalDate date = today; !date.isAfter(end); date = date.plusDays(1)) {

                if (date.getDayOfWeek().getValue() == av.getDayOfWeek()) {

                    LocalTime t = av.getStartTime();

                    while (!t.plusMinutes(av.getSlotDurationMinutes()).isAfter(av.getEndTime())) {

                        LocalTime slotEnd = t.plusMinutes(av.getSlotDurationMinutes());
                        final LocalTime startTime = t;
                        final LocalDate slotDate = date;

                        boolean exists = slotRepository
                                .findNextPage(
                                        interviewerId,
                                        slotDate.minusDays(1),
                                        LocalTime.MIDNIGHT,
                                        PageRequest.of(0, 100)
                                )
                                .stream()
                                .anyMatch(s ->
                                        s.getSlotDate().equals(slotDate) &&
                                                s.getStartTime().equals(startTime)
                                );

                        if (!exists) {
                            Slot slot = Slot.builder()
                                    .interviewerId(interviewerId)
                                    .availabilityId(av.getId())
                                    .slotDate(slotDate)
                                    .startTime(startTime)
                                    .endTime(slotEnd)
                                    .capacity(1)
                                    .bookedCount(0)
                                    .status(Slot.Status.OPEN)
                                    .build();

                            slotRepository.save(slot);
                        }

                        t = slotEnd;
                    }
                }
            }
        }
    }


    @Transactional
    public void generateForAvailability(Long availabilityId) {
        InterviewerAvailability av =
                availabilityRepository.findById(availabilityId).orElseThrow();
        generateSlotsForInterviewer(av.getInterviewerId());
    }
}