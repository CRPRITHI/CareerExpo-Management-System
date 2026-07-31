package com.careerexpo.model;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Represents a job-seeker registered at the expo.
 */
public class Candidate {

    public enum Status {
        WAITING,             // in the registration/queue line
        SCREENING,           // resume screening in progress
        SCREENED,            // screening complete, score assigned
        INTERVIEW_SCHEDULED,
        SELECTED,
        REJECTED
    }

    private int candidateId;          // 0 until persisted / assigned by DB
    private int tokenNumber;          // queue token assigned at registration
    private String name;
    private String email;
    private String phone;
    private Set<String> skills;       // normalized (lower-case) skill set
    private int experienceYears;
    private double resumeScore;       // computed by ResumeScreeningService
    private Status status;
    private LocalDateTime registeredAt;

    public Candidate(String name, String email, String phone,
                      Set<String> skills, int experienceYears) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.skills = new LinkedHashSet<>();
        if (skills != null) {
            for (String s : skills) {
                this.skills.add(s.trim().toLowerCase());
            }
        }
        this.experienceYears = experienceYears;
        this.status = Status.WAITING;
        this.resumeScore = 0.0;
        this.registeredAt = LocalDateTime.now();
    }

    // Used when hydrating a Candidate straight from the database.
    public Candidate(int candidateId, int tokenNumber, String name, String email, String phone,
                      Set<String> skills, int experienceYears, double resumeScore,
                      Status status, LocalDateTime registeredAt) {
        this.candidateId = candidateId;
        this.tokenNumber = tokenNumber;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.skills = skills != null ? skills : new LinkedHashSet<>();
        this.experienceYears = experienceYears;
        this.resumeScore = resumeScore;
        this.status = status;
        this.registeredAt = registeredAt;
    }

    public int getCandidateId() { return candidateId; }
    public void setCandidateId(int candidateId) { this.candidateId = candidateId; }

    public int getTokenNumber() { return tokenNumber; }
    public void setTokenNumber(int tokenNumber) { this.tokenNumber = tokenNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Set<String> getSkills() { return skills; }
    public void setSkills(Set<String> skills) { this.skills = skills; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public double getResumeScore() { return resumeScore; }
    public void setResumeScore(double resumeScore) { this.resumeScore = resumeScore; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDateTime getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(LocalDateTime registeredAt) { this.registeredAt = registeredAt; }

    @Override
    public String toString() {
        return String.format("[Token #%d] %s (ID:%d) | %d yrs exp | skills=%s | score=%.1f | status=%s",
                tokenNumber, name, candidateId, experienceYears, skills, resumeScore, status);
    }
}
