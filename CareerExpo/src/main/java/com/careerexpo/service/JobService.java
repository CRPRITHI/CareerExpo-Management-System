package com.careerexpo.service;

import com.careerexpo.dao.JobDAO;
import com.careerexpo.model.Job;

import java.util.List;

public class JobService {

    private final JobDAO jobDAO = new JobDAO();

    // Add Job
    public boolean addJob(Job job) {
        return jobDAO.addJob(job);
    }

    // View All Jobs
    public List<Job> getAllJobs() {
        return jobDAO.getAllJobs();
    }

    // Search Job
    public Job getJobById(int jobId) {
        return jobDAO.getJobById(jobId);
    }

    // Update Job
    public boolean updateJob(Job job) {
        return jobDAO.updateJob(job);
    }

    // Delete Job
    public boolean deleteJob(int jobId) {
        return jobDAO.deleteJob(jobId);
    }


public List<Job> getJobsByLocation(String location) {

    return jobDAO.getJobsByLocation(location);

}

public List<Job> getJobsByEligibility(String eligibility) {

    return jobDAO.getJobsByEligibility(eligibility);

}

public List<Job> getJobsByMinimumSalary(double salary) {

    return jobDAO.getJobsByMinimumSalary(salary);

}
}