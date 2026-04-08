package com.hospital;

import com.hospital.model.*;
import com.hospital.service.ScheduleService;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalTime;

public class ScheduleServiceTest {

    @Test
    void testNoConflict() {
        Doctor doc = new Doctor(1, "Test Doctor");
        ScheduleService service = new ScheduleService();

        TimeSlot t1 = new TimeSlot(LocalTime.of(9, 0), LocalTime.of(10, 0));
        TimeSlot t2 = new TimeSlot(LocalTime.of(10, 0), LocalTime.of(11, 0));

        assertTrue(service.addAvailability(doc, t1));
        assertTrue(service.addAvailability(doc, t2));
    }

    @Test
    void testConflict() {
        Doctor doc = new Doctor(1, "Test Doctor");
        ScheduleService service = new ScheduleService();

        TimeSlot t1 = new TimeSlot(LocalTime.of(9, 0), LocalTime.of(10, 0));
        TimeSlot t2 = new TimeSlot(LocalTime.of(9, 30), LocalTime.of(10, 30));

        service.addAvailability(doc, t1);
        assertFalse(service.addAvailability(doc, t2));
    }

    @Test
    void testValidation() {
        Doctor doc = new Doctor(1, "Test Doctor");
        ScheduleService service = new ScheduleService();

        doc.addTimeSlot(new TimeSlot(LocalTime.of(9, 0), LocalTime.of(10, 0)));
        doc.addTimeSlot(new TimeSlot(LocalTime.of(9, 30), LocalTime.of(10, 30)));

        assertFalse(service.validateAvailability(doc));
    }
}