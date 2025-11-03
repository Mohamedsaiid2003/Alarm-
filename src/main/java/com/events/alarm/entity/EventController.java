package com.events.alarm.entity;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/vi/")
public class EventController {

    @Autowired
    private EventsRepository eventsRepository;
    @Autowired
    private EventsService eventsService;

    @GetMapping(path = "getdata")
    public List<Events> findAll() {
        return eventsRepository.findAll();
    }
    @PostMapping(path = "addevent")
    public Events save(@RequestBody Events events) {
        return eventsRepository.save(events);
    }

}
