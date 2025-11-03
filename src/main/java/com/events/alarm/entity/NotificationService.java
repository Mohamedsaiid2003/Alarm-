package com.events.alarm.entity;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    @Autowired
    private EventsRepository eventsRepository;
    @Scheduled(fixedRate = 300000)
    public void checkEventsBeforeOneHour() {
        List<Events> events = eventsRepository.findAll();
        LocalDateTime now = LocalDateTime.now();

        for (Events event : events) {
            if (event.getEventDateTime() == null) continue;

            Duration duration = Duration.between(now, event.getEventDateTime());
            long minutesRemaining = duration.toMinutes();

            // ✅ لو باقي أقل من ساعة (60 دقيقة) وأكتر من 0 دقيقة
            if (minutesRemaining <= 60 && minutesRemaining > 0) {
                System.out.println("🚨 Reminder: Event '" + event.getEventName() +
                        "' will start in " + minutesRemaining + " minutes.");
            }
        }
    }

}
