package com.company.interviewsystem.service;

import com.company.interviewsystem.domain.InterviewerAvailability;
import com.company.interviewsystem.repository.InterviewerAvailabilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InterviewerAvailabilityService {

    @Autowired
    private InterviewerAvailabilityRepository availabilityRepository;

    @Autowired
    private SlotGeneratorService slotGeneratorService;

    public InterviewerAvailability create(InterviewerAvailability a) {
        InterviewerAvailability saved = availabilityRepository.save(a);
        // generate slots for next two weeks
        slotGeneratorService.generateForAvailability(saved.getId());
        return saved;
    }

    @Transactional
    public InterviewerAvailability update(Long id, InterviewerAvailability updated) {
        InterviewerAvailability existing = availabilityRepository.findById(id).orElseThrow();
        existing.setStartTime(updated.getStartTime());
        existing.setEndTime(updated.getEndTime());
        existing.setSlotDurationMinutes(updated.getSlotDurationMinutes());
        existing.setDayOfWeek(updated.getDayOfWeek());
        existing.setMaxInterviewsPerWeek(updated.getMaxInterviewsPerWeek());
        existing.setActive(updated.getActive());
        InterviewerAvailability saved = availabilityRepository.save(existing);
        // regenerate slots safely
        slotGeneratorService.generateForAvailability(saved.getId());
        return saved;
    }

    public List<InterviewerAvailability> listForInterviewer(Long interviewerId) {
        return availabilityRepository.findByInterviewerIdAndActive(interviewerId, true);
    }
}
