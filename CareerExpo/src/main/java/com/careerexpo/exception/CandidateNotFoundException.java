package com.careerexpo.exception;

/**
 * Thrown when a candidate lookup by ID or email fails to find a match.
 */
public class CandidateNotFoundException extends CareerExpoException {

    public CandidateNotFoundException(int candidateId) {
        super("No candidate found with ID: " + candidateId);
    }

    public CandidateNotFoundException(String identifier) {
        super("No candidate found matching: " + identifier);
    }
}
