package com.hospital;

import com.hospital.model.*;
import com.hospital.service.ScheduleService;

import java.time.LocalTime;

public class App {
    public static void main(String[] args) {

        Doctor doc = new Doctor(1, "Dr. Smith");
        ScheduleService service = new ScheduleService();

        TimeSlot t1 = new TimeSlot(LocalTime.of(9, 0), LocalTime.of(10, 0));
        TimeSlot t2 = new TimeSlot(LocalTime.of(10, 0), LocalTime.of(11, 0));

        System.out.println("Added: " + service.addAvailability(doc, t1));
        System.out.println("Added: " + service.addAvailability(doc, t2));

        System.out.println("Valid Schedule: " + service.validateAvailability(doc));
    }
}