package com.company.interviewsystem.controller;

import com.company.interviewsystem.domain.Slot;
import com.company.interviewsystem.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/slots")
public class SlotManagementController {

    @Autowired
    private SlotRepository slotRepository;

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSlot(@PathVariable Long id, @RequestBody Slot body) {
        Optional<Slot> opt = slotRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Slot not found");
        Slot s = opt.get();
        if (s.getBookedCount() > 0) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Cannot modify a slot that has bookings");
        }
        s.setStartTime(body.getStartTime());
        s.setEndTime(body.getEndTime());
        s.setCapacity(body.getCapacity());
        s.setStatus(body.getStatus());
        slotRepository.save(s);
        return ResponseEntity.ok(s);
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<?> cancelSlot(@PathVariable Long id) {
        Optional<Slot> opt = slotRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Slot not found");
        Slot s = opt.get();
        if (s.getBookedCount() > 0) return ResponseEntity.status(HttpStatus.CONFLICT).body("Cannot cancel slot with bookings");
        s.setStatus(Slot.Status.CANCELLED);
        slotRepository.save(s);
        return ResponseEntity.ok(s);
    }
}
