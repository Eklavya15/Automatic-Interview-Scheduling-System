package com.company.interviewsystem.scheduler;

import com.company.interviewsystem.service.SlotGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Nightly scheduler stub. For production implement iteration over interviewers
 * and invoke SlotGeneratorService.generateSlotsForInterviewer(interviewerId).
 */
@Component
public class SlotGenerationScheduler {

    @Autowired
    private SlotGeneratorService generator;

    // every night at 2am
    @Scheduled(cron = "0 0 2 * * ?")
    public void nightlyGenerate() {
        // stub: implement iteration to call generator.generateSlotsForInterviewer(id)
        // left intentionally blank to avoid heavy logic here.
    }
}
