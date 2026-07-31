package com.careerexpo.dao;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.careerexpo.config.DBConnection;

public class ReportDAO {

    // Total Students
    public int getTotalStudents() {

        return getCount("SELECT COUNT(*) FROM students");

    }

    // Total Companies
    public int getTotalCompanies() {

        return getCount("SELECT COUNT(*) FROM companies");

    }

    // Total Jobs
    public int getTotalJobs() {

        return getCount("SELECT COUNT(*) FROM jobs");

    }

    // Total Applications
    public int getTotalRegistrations() {

        return getCount("SELECT COUNT(*) FROM registrations");

    }

    // Total Interviews
    public int getTotalInterviews() {

        return getCount("SELECT COUNT(*) FROM interviews");

    }

    // Selected Students
    public int getSelectedStudents() {

        return getCount(
                "SELECT COUNT(*) FROM interviews WHERE status='Selected'"
        );

    }

    // Rejected Students
    public int getRejectedStudents() {

        return getCount(
                "SELECT COUNT(*) FROM interviews WHERE status='Rejected'"
        );

    }

    // Common Count Method
    private int getCount(String sql) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;
    }

    // Interview Status Summary
    public void getInterviewStatusSummary() {

        String sql = "SELECT status, COUNT(*) total " +
                     "FROM interviews GROUP BY status";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== Interview Status Summary =====");

            while (rs.next()) {

                System.out.println(
                        rs.getString("status")
                                + " : "
                                + rs.getInt("total")
                );

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}
