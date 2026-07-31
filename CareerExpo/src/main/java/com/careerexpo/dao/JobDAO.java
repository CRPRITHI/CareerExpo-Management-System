package com.careerexpo.dao;

import com.careerexpo.model.Job;
import com.careerexpo.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    // Add Job
    public boolean addJob(Job job) {

        String sql = "INSERT INTO jobs(company_id, job_title, salary, location, eligibility) VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, job.getCompanyId());
            ps.setString(2, job.getJobTitle());
            ps.setDouble(3, job.getSalary());
            ps.setString(4, job.getLocation());
            ps.setString(5, job.getEligibility());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Jobs
    public List<Job> getAllJobs() {

        List<Job> jobs = new ArrayList<>();

        String sql = "SELECT * FROM jobs";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Job job = new Job();

                job.setJobId(rs.getInt("job_id"));
                job.setCompanyId(rs.getInt("company_id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setSalary(rs.getDouble("salary"));
                job.setLocation(rs.getString("location"));
                job.setEligibility(rs.getString("eligibility"));

                jobs.add(job);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return jobs;
    }

    // Search Job By ID
    public Job getJobById(int jobId) {

        String sql = "SELECT * FROM jobs WHERE job_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Job job = new Job();

                job.setJobId(rs.getInt("job_id"));
                job.setCompanyId(rs.getInt("company_id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setSalary(rs.getDouble("salary"));
                job.setLocation(rs.getString("location"));
                job.setEligibility(rs.getString("eligibility"));

                return job;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update Job
    public boolean updateJob(Job job) {

        String sql = "UPDATE jobs SET company_id=?, job_title=?, salary=?, location=?, eligibility=? WHERE job_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, job.getCompanyId());
            ps.setString(2, job.getJobTitle());
            ps.setDouble(3, job.getSalary());
            ps.setString(4, job.getLocation());
            ps.setString(5, job.getEligibility());
            ps.setInt(6, job.getJobId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Job
    public boolean deleteJob(int jobId) {

        String sql = "DELETE FROM jobs WHERE job_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


public List<Job> getJobsByLocation(String location) {

    List<Job> jobs = new ArrayList<>();

    String sql = "SELECT * FROM jobs WHERE location=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, location);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Job job = new Job();

            job.setJobId(rs.getInt("job_id"));
            job.setCompanyId(rs.getInt("company_id"));
            job.setJobTitle(rs.getString("job_title"));
            job.setSalary(rs.getDouble("salary"));
            job.setLocation(rs.getString("location"));
            job.setEligibility(rs.getString("eligibility"));

            jobs.add(job);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return jobs;
}

public List<Job> getJobsByEligibility(String eligibility) {

    List<Job> jobs = new ArrayList<>();

    String sql = "SELECT * FROM jobs WHERE eligibility=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, eligibility);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Job job = new Job();

            job.setJobId(rs.getInt("job_id"));
            job.setCompanyId(rs.getInt("company_id"));
            job.setJobTitle(rs.getString("job_title"));
            job.setSalary(rs.getDouble("salary"));
            job.setLocation(rs.getString("location"));
            job.setEligibility(rs.getString("eligibility"));

            jobs.add(job);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return jobs;
}

public List<Job> getJobsByMinimumSalary(double salary) {

    List<Job> jobs = new ArrayList<>();

    String sql = "SELECT * FROM jobs WHERE salary>=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setDouble(1, salary);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Job job = new Job();

            job.setJobId(rs.getInt("job_id"));
            job.setCompanyId(rs.getInt("company_id"));
            job.setJobTitle(rs.getString("job_title"));
            job.setSalary(rs.getDouble("salary"));
            job.setLocation(rs.getString("location"));
            job.setEligibility(rs.getString("eligibility"));

            jobs.add(job);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return jobs;
}
}