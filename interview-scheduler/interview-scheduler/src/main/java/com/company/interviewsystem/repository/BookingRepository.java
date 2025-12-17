package com.company.interviewsystem.repository;

import com.company.interviewsystem.domain.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Prevent duplicate booking
    boolean existsBySlotIdAndCandidateId(Long slotId, Long candidateId);
}
