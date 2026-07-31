package com.careerexpo.service;

import com.careerexpo.dao.CandidateDAO;
import com.careerexpo.exception.CareerExpoException;
import com.careerexpo.model.Candidate;
import com.careerexpo.util.CustomQueue;

import java.sql.SQLException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Manages the live "waiting line" of candidates using a custom FIFO queue
 * (see util.CustomQueue). This is the piece of the system responsible for
 * reducing perceived waiting time: candidates are called strictly in
 * arrival order, and average wait time is tracked for reporting.
 */
public class QueueManagementService {

    private final CustomQueue<Candidate> waitingQueue = new CustomQueue<>();
    private final CandidateDAO candidateDAO;

    // running stats for the "reduced waiting time" reporting requirement
    private long totalWaitSeconds = 0;
    private int servedCount = 0;

    public QueueManagementService(CandidateDAO candidateDAO) {
        this.candidateDAO = candidateDAO;
    }

    public void enqueueCandidate(Candidate candidate) {
        waitingQueue.enqueue(candidate);
    }

    /**
     * Calls the next candidate in line for screening/interview, updates
     * their status in the DB, and records how long they waited.
     */
    public Candidate callNextCandidate() throws CareerExpoException {
        try {
            Candidate next = waitingQueue.dequeue();
            recordWait(next);
            next.setStatus(Candidate.Status.SCREENING);
            candidateDAO.updateStatus(next.getCandidateId(), Candidate.Status.SCREENING);
            return next;
        } catch (NoSuchElementException e) {
            throw new CareerExpoException("No candidates currently waiting in the queue.");
        } catch (SQLException e) {
            throw new CareerExpoException("Database error while updating candidate status: " + e.getMessage(), e);
        }
    }

    public Candidate peekNext() throws CareerExpoException {
        try {
            return waitingQueue.peek();
        } catch (NoSuchElementException e) {
            throw new CareerExpoException("No candidates currently waiting in the queue.");
        }
    }

    public int queueLength() {
        return waitingQueue.size();
    }

    public List<Candidate> viewQueueSnapshot() {
        List<Candidate> snapshot = new ArrayList<>();
        for (Candidate c : waitingQueue) {
            snapshot.add(c);
        }
        return snapshot;
    }

    private void recordWait(Candidate candidate) {
        long waitedSeconds = Duration.between(candidate.getRegisteredAt(), LocalDateTime.now()).getSeconds();
        totalWaitSeconds += Math.max(waitedSeconds, 0);
        servedCount++;
    }

    /**
     * @return average wait time in seconds across all candidates served so far,
     *         or 0 if nobody has been served yet.
     */
    public double getAverageWaitSeconds() {
        return servedCount == 0 ? 0.0 : (double) totalWaitSeconds / servedCount;
    }

    public int getServedCount() {
        return servedCount;
    }
}
