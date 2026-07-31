package com.careerexpo.exception;

/**
 * Thrown when a requested job opening does not exist.
 */
public class JobNotFoundException extends CareerExpoException {

    public JobNotFoundException(int jobId) {
        super("No job opening found with ID: " + jobId);
    }
}
