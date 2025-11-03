package com.events.alarm.entity;

import jdk.jfr.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventsService {

    @Autowired
    private EventsRepository eventsRepository;

    public List<Events> findAllByOrderByCreatedAtDesc() {
        return eventsRepository.findAll();
    }
    public void addEvent(Events event) {
        eventsRepository.save(event);
    }


}

