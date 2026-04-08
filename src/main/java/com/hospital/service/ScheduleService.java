package com.hospital.service;

import com.hospital.model.Doctor;
import com.hospital.model.TimeSlot;

public class ScheduleService {

    // Add availability (with conflict check)
    public boolean addAvailability(Doctor doctor, TimeSlot newSlot) {

        for (TimeSlot existing : doctor.getAvailability()) {
            if (existing.conflictsWith(newSlot)) {
                return false; // ❌ conflict
            }
        }

        doctor.addTimeSlot(newSlot);
        return true; // ✅ success
    }

    // Validate all slots
    public boolean validateAvailability(Doctor doctor) {

        for (int i = 0; i < doctor.getAvailability().size(); i++) {
            for (int j = i + 1; j < doctor.getAvailability().size(); j++) {

                TimeSlot t1 = doctor.getAvailability().get(i);
                TimeSlot t2 = doctor.getAvailability().get(j);

                if (t1.conflictsWith(t2)) {
                    return false;
                }
            }
        }
        return true;
    }
}