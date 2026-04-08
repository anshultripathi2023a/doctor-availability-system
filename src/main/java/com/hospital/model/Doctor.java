package com.hospital.model;

import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private int id;
    private String name;
    private List<TimeSlot> availability;

    public Doctor(int id, String name) {
        this.id = id;
        this.name = name;
        this.availability = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<TimeSlot> getAvailability() {
        return availability;
    }

    public void addTimeSlot(TimeSlot slot) {
        availability.add(slot);
    }
}