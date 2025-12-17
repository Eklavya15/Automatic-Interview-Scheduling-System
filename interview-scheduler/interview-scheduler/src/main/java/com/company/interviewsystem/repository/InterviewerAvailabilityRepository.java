package com.company.interviewsystem.repository;

import com.company.interviewsystem.domain.InterviewerAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InterviewerAvailabilityRepository extends JpaRepository<InterviewerAvailability, Long> {

    List<InterviewerAvailability> findByInterviewerIdAndActive(Long interviewerId, Boolean active);
}
