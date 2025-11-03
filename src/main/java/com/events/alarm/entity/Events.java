package com.events.alarm.entity;

import jakarta.persistence.*;

import jakarta.persistence.*;
import java.time.Duration;
import java.time.LocalDateTime;
import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity(name = "usres")
@Table(name = "events")
public class Events {
    @Id
    @SequenceGenerator(
            name = "events_sequence",
            sequenceName = "events_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "events_sequence"
    )
    @Column(
            name = "id",
            updatable = false
    )
    private Long id;
    @Column(
            name = "eventName",
            columnDefinition = "TEXT"
    )
    private String eventName;
    @Column(
            name = "event_datetime")
    private LocalDateTime eventDateTime;
    public Events() {
    }

    public Events(String eventName, LocalDateTime eventDateTime) {
        this.eventName = eventName;
        this.eventDateTime = eventDateTime;
    }

    public Events(Long id, String eventName, LocalDateTime eventDateTime) {
        this.id = id;
        this.eventName = eventName;
        this.eventDateTime = eventDateTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public LocalDateTime getEventDateTime() {
        return eventDateTime;
    }
    @Transient
    public String getTimeRemaining() {
        if (eventDateTime == null) return "No date set";
        LocalDateTime now = LocalDateTime.now();

        if (eventDateTime.isBefore(now)) {
            return "The event has already passed.";
        }

        Duration duration = Duration.between(now, eventDateTime);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;

        return String.format("%d hours and %d minutes remaining", hours, minutes);
    }

    public void setEventDateTime(LocalDateTime eventDateTime) {
        this.eventDateTime = eventDateTime;
    }
}
