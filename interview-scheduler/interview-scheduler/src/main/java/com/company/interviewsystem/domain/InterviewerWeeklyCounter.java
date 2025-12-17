package com.company.interviewsystem.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "interviewer_weekly_counter",
       uniqueConstraints = @UniqueConstraint(columnNames = {"interviewerId","weekStartDate"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterviewerWeeklyCounter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long interviewerId;
    private LocalDate weekStartDate;

    private Integer bookedCount = 0;
}
