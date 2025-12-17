package com.company.interviewsystem.repository;

import com.company.interviewsystem.domain.Slot;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.persistence.LockModeType;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {

    // Pessimistic lock to prevent double booking
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Slot s WHERE s.id = :id")
    Optional<Slot> findByIdForUpdate(@Param("id") Long id);

    // Filter by date range
    List<Slot> findByInterviewerIdAndSlotDateBetweenAndStatus(
            Long interviewerId,
            LocalDate from,
            LocalDate to,
            Slot.Status status
    );

    // Cursor-based pagination
    @Query("""
        SELECT s FROM Slot s
        WHERE s.interviewerId = :iid 
          AND s.status = 'OPEN'
          AND (s.slotDate > :date OR (s.slotDate = :date AND s.startTime > :time))
        ORDER BY s.slotDate ASC, s.startTime ASC
        """)
    List<Slot> findNextPage(
            @Param("iid") Long interviewerId,
            @Param("date") LocalDate lastDate,
            @Param("time") LocalTime lastTime,
            Pageable pageable
    );
}
