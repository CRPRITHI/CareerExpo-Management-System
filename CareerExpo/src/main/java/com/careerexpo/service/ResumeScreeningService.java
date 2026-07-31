package com.careerexpo.service;

import com.careerexpo.dao.CandidateDAO;
import com.careerexpo.exception.CareerExpoException;
import com.careerexpo.model.Candidate;
import com.careerexpo.model.Job;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Screens candidates against job openings using a weighted skill-match
 * score, then ranks candidates using the Collections Framework
 * (List + Comparator + Collections.sort).
 *
 * Score formula (0-100):
 *   70% * (matched required skills / total required skills)
 *   30% * min(candidate experience / job min experience, 1.0)   [capped at 1]
 *   If job requires 0 years experience, that component is awarded in full.
 */
public class ResumeScreeningService {

    private static final double SKILL_WEIGHT = 0.70;
    private static final double EXPERIENCE_WEIGHT = 0.30;

    private final CandidateDAO candidateDAO;

    public ResumeScreeningService(CandidateDAO candidateDAO) {
        this.candidateDAO = candidateDAO;
    }

    /**
     * Computes a 0-100 match score for a single candidate against a job.
     */
    public double computeMatchScore(Candidate candidate, Job job) {
        Set<String> required = job.getRequiredSkills();
        Set<String> candidateSkills = candidate.getSkills();

        double skillComponent;
        if (required.isEmpty()) {
            skillComponent = 1.0; // no specific requirement -> full marks
        } else {
            Set<String> matched = new HashSet<>(required);
            matched.retainAll(candidateSkills);
            skillComponent = (double) matched.size() / required.size();
        }

        double experienceComponent;
        if (job.getMinExperience() <= 0) {
            experienceComponent = 1.0;
        } else {
            experienceComponent = Math.min(
                    (double) candidate.getExperienceYears() / job.getMinExperience(), 1.0);
        }

        double score = (skillComponent * SKILL_WEIGHT + experienceComponent * EXPERIENCE_WEIGHT) * 100.0;
        return Math.round(score * 10.0) / 10.0; // one decimal place
    }

    /**
     * Screens a candidate against a job, persists the resulting score and
     * updated status (SCREENED), and returns the score.
     */
    public double screenCandidate(Candidate candidate, Job job) throws CareerExpoException {
        double score = computeMatchScore(candidate, job);
        candidate.setResumeScore(score);
        candidate.setStatus(Candidate.Status.SCREENED);
        try {
            candidateDAO.updateStatusAndScore(candidate.getCandidateId(), Candidate.Status.SCREENED, score);
        } catch (SQLException e) {
            throw new CareerExpoException("Database error while saving screening result: " + e.getMessage(), e);
        }
        return score;
    }

    /**
     * Ranks a list of candidates against a given job, highest match score first.
     * Demonstrates Collections Framework usage (List + Comparator.comparingDouble).
     */
    public List<Candidate> rankCandidatesForJob(List<Candidate> candidates, Job job) {
        // Ensure each candidate has an up-to-date score for THIS job before sorting.
        for (Candidate c : candidates) {
            c.setResumeScore(computeMatchScore(c, job));
        }
        return candidates.stream()
                .sorted(Comparator.comparingDouble(Candidate::getResumeScore).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Filters candidates that meet a minimum score threshold for a job -
     * useful for shortlisting before interview scheduling.
     */
    public List<Candidate> shortlist(List<Candidate> candidates, Job job, double minScore) {
        return rankCandidatesForJob(candidates, job).stream()
                .filter(c -> c.getResumeScore() >= minScore)
                .collect(Collectors.toList());
    }
}
