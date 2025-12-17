package com.company.interviewsystem.controller;

import com.company.interviewsystem.domain.InterviewerAvailability;
import com.company.interviewsystem.service.InterviewerAvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviewers")
public class InterviewerAvailabilityController {

    @Autowired
    private InterviewerAvailabilityService availabilityService;

    @PostMapping("/{iid}/availability")
    public ResponseEntity<?> createAvailability(@PathVariable Long iid, @RequestBody InterviewerAvailability body) {
        body.setInterviewerId(iid);
        InterviewerAvailability created = availabilityService.create(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{iid}/availability/{aid}")
    public ResponseEntity<?> updateAvailability(@PathVariable Long iid, @PathVariable Long aid, @RequestBody InterviewerAvailability body) {
        body.setInterviewerId(iid);
        InterviewerAvailability updated = availabilityService.update(aid, body);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{iid}/availability")
    public List<InterviewerAvailability> list(@PathVariable Long iid) {
        return availabilityService.listForInterviewer(iid);
    }
}
