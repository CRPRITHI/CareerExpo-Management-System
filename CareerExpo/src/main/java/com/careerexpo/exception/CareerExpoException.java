package com.careerexpo.exception;

/**
 * Base checked exception for all CareerExpo application-level errors.
 * All custom exceptions in the system extend this class so that calling
 * code can choose to catch broad (CareerExpoException) or specific
 * (DuplicateRegistrationException, CandidateNotFoundException, etc.) errors.
 */
public class CareerExpoException extends Exception {

    public CareerExpoException(String message) {
        super(message);
    }

    public CareerExpoException(String message, Throwable cause) {
        super(message, cause);
    }
}
