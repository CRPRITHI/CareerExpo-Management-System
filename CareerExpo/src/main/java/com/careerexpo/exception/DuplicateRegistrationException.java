package com.careerexpo.exception;

/**
 * Thrown when a candidate attempts to register with an email address
 * that already exists in the system for the current expo session.
 */
public class DuplicateRegistrationException extends CareerExpoException {

    public DuplicateRegistrationException(String email) {
        super("Candidate with email '" + email + "' is already registered for this expo.");
    }
}
