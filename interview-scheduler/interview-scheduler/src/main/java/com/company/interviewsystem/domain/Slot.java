package com.company.interviewsystem.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(
    name = "slot",
    uniqueConstraints = @UniqueConstraint(columnNames = {"interviewerId", "slotDate", "startTime"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long interviewerId;
    private Long availabilityId;

    private LocalDate slotDate;
    private LocalTime startTime;
    private LocalTime endTime;

    private Integer capacity;
    private Integer bookedCount = 0;

    @Enumerated(EnumType.STRING)
    private Status status = Status.OPEN;

    @Version
    private Long version;

    public enum Status {
        OPEN, FULL, CANCELLED
    }
}
