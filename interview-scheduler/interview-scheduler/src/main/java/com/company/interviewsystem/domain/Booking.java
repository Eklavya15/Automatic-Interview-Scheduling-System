package com.company.interviewsystem.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "booking",
    uniqueConstraints = @UniqueConstraint(columnNames = {"candidateId", "slot_id"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slot_id")
    private Slot slot;

    private Long candidateId;

    @Enumerated(EnumType.STRING)
    private Status status = Status.CONFIRMED;

    public enum Status {
        CONFIRMED, CANCELLED
    }
}
