package com.company.interviewsystem.controller;

import com.company.interviewsystem.domain.Booking;
import com.company.interviewsystem.domain.Slot;
import com.company.interviewsystem.service.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SlotController {

    @Autowired
    private SlotService slotService;

    /**
     * Cursor-based listing of slots.
     * GET /api/interviewers/{iid}/slots?lastDate=YYYY-MM-DD&lastTime=HH:MM:SS&size=10
     */
    @GetMapping("/interviewers/{iid}/slots")
    public List<Slot> listSlots(
            @PathVariable Long iid,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate lastDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime lastTime,
            @RequestParam(defaultValue = "10") int size
    ) {
        return slotService.listSlotsCursor(iid, lastDate, lastTime, size);
    }

    /**
     * Book a slot for a candidate.
     * POST /api/slots/{slotId}/book
     * Body: { "candidateId": 123 }
     */
    @PostMapping("/slots/{slotId}/book")
    public ResponseEntity<?> bookSlot(@PathVariable Long slotId, @RequestBody Map<String, Long> body) {
        Long candidateId = body.get("candidateId");
        Booking booking = slotService.bookSlot(slotId, candidateId);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }
}
