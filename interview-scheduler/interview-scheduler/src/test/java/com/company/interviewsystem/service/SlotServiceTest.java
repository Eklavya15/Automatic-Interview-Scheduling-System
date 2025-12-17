package com.company.interviewsystem.service;

import com.company.interviewsystem.domain.Slot;
import com.company.interviewsystem.repository.BookingRepository;
import com.company.interviewsystem.repository.SlotRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class SlotServiceTest {

    @Mock SlotRepository slotRepository;
    @Mock BookingRepository bookingRepository;
    SlotService slotService;

    @BeforeEach
    void setup(){
        MockitoAnnotations.openMocks(this);
        slotService = new SlotService();
        slotService.slotRepository = slotRepository;
        slotService.bookingRepository = bookingRepository;
    }

    @Test
    void bookSlot_incrementsBookedCount() {
        Slot s = Slot.builder()
                .id(1L)
                .capacity(1)
                .bookedCount(0)
                .status(Slot.Status.OPEN)
                .slotDate(LocalDate.now())
                .startTime(LocalTime.of(9,0))
                .build();

        when(slotRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(s));
        when(bookingRepository.existsBySlotIdAndCandidateId(1L, 10L)).thenReturn(false);

        var b = slotService.bookSlot(1L, 10L);
        assertNotNull(b);
        verify(slotRepository, times(1)).save(s);
        assertEquals(1, s.getBookedCount());
    }
}
