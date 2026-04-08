package com.hospital.model;

import java.time.LocalTime;

public class TimeSlot {
    private LocalTime start;
    private LocalTime end;

    public TimeSlot(LocalTime start, LocalTime end) {
        if (start.isAfter(end) || start.equals(end)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
        this.start = start;
        this.end = end;
    }

    public LocalTime getStart() {
        return start;
    }

    public LocalTime getEnd() {
        return end;
    }

    // ✅ FIXED conflict logic
    public boolean conflictsWith(TimeSlot other) {
        return this.start.isBefore(other.getEnd()) &&
               this.end.isAfter(other.getStart());
    }
}