package com.careerexpo.dao;


import com.careerexpo.model.Interview;
import com.careerexpo.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InterviewDAO {

    // Add Interview
    public boolean addInterview(Interview interview) {

        String sql = "INSERT INTO interviews(registration_id, interview_date, interview_time, status) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, interview.getRegistrationId());
            ps.setDate(2, interview.getInterviewDate());
            ps.setString(3, interview.getInterviewTime());
            ps.setString(4, interview.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Interviews
    public List<Interview> getAllInterviews() {

        List<Interview> interviews = new ArrayList<>();

        String sql = "SELECT * FROM interviews";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Interview interview = new Interview();

                interview.setInterviewId(rs.getInt("interview_id"));
                interview.setRegistrationId(rs.getInt("registration_id"));
                interview.setInterviewDate(rs.getDate("interview_date"));
                interview.setInterviewTime(rs.getString("interview_time"));
                interview.setStatus(rs.getString("status"));

                interviews.add(interview);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return interviews;
    }

    // Search Interview By ID
    public Interview getInterviewById(int interviewId) {

        String sql = "SELECT * FROM interviews WHERE interview_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, interviewId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Interview interview = new Interview();

                interview.setInterviewId(rs.getInt("interview_id"));
                interview.setRegistrationId(rs.getInt("registration_id"));
                interview.setInterviewDate(rs.getDate("interview_date"));
                interview.setInterviewTime(rs.getString("interview_time"));
                interview.setStatus(rs.getString("status"));

                return interview;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update Interview
    public boolean updateInterview(Interview interview) {

        String sql = "UPDATE interviews SET registration_id=?, interview_date=?, interview_time=?, status=? WHERE interview_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, interview.getRegistrationId());
            ps.setDate(2, interview.getInterviewDate());
            ps.setString(3, interview.getInterviewTime());
            ps.setString(4, interview.getStatus());
            ps.setInt(5, interview.getInterviewId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Interview
    public boolean deleteInterview(int interviewId) {

        String sql = "DELETE FROM interviews WHERE interview_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, interviewId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
