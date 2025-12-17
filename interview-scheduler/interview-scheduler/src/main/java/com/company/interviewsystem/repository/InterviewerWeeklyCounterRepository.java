package com.company.interviewsystem.repository;

import com.company.interviewsystem.domain.InterviewerWeeklyCounter;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.persistence.LockModeType;


import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface InterviewerWeeklyCounterRepository extends JpaRepository<InterviewerWeeklyCounter, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT c FROM InterviewerWeeklyCounter c
        WHERE c.interviewerId = :iid
          AND c.weekStartDate = :weekStartDate
        """)
    Optional<InterviewerWeeklyCounter> findByInterviewerIdAndWeekStartDateForUpdate(
            @Param("iid") Long interviewerId,
            @Param("weekStartDate") LocalDate weekStartDate);
}
