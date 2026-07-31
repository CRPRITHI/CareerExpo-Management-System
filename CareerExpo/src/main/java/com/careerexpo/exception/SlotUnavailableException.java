package com.careerexpo.exception;

/**
 * Thrown when an interview cannot be scheduled because the requested
 * recruiter/time-slot combination is already booked, or no slots remain.
 */
public class SlotUnavailableException extends CareerExpoException {

    public SlotUnavailableException(String reason) {
        super("Interview slot unavailable: " + reason);
    }
}
