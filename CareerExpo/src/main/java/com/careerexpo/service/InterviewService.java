package com.careerexpo.service;

import com.careerexpo.dao.InterviewDAO;
import com.careerexpo.model.Interview;

import java.util.List;

public class InterviewService {

    private final InterviewDAO interviewDAO = new InterviewDAO();

    // Add Interview
    public boolean addInterview(Interview interview) {
        return interviewDAO.addInterview(interview);
    }

    // View All Interviews
    public List<Interview> getAllInterviews() {
        return interviewDAO.getAllInterviews();
    }

    // Search Interview
    public Interview getInterviewById(int interviewId) {
        return interviewDAO.getInterviewById(interviewId);
    }

    // Update Interview
    public boolean updateInterview(Interview interview) {
        return interviewDAO.updateInterview(interview);
    }

    // Delete Interview
    public boolean deleteInterview(int interviewId) {
        return interviewDAO.deleteInterview(interviewId);
    }
}