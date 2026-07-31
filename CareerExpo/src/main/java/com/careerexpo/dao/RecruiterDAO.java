package com.careerexpo.dao;

import com.careerexpo.model.Recruiter;
import com.careerexpo.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access object for the `recruiters` table.
 */
public class RecruiterDAO {

    public int insert(Recruiter r) throws SQLException {
        String sql = "INSERT INTO recruiters (name, company, designation) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, r.getName());
            ps.setString(2, r.getCompany());
            ps.setString(3, r.getDesignation());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int generatedId = keys.getInt(1);
                    r.setRecruiterId(generatedId);
                    return generatedId;
                }
            }
        }
        return -1;
    }

    public Recruiter findById(int recruiterId) throws SQLException {
        String sql = "SELECT * FROM recruiters WHERE recruiter_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, recruiterId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public List<Recruiter> findAll() throws SQLException {
        List<Recruiter> result = new ArrayList<>();
        String sql = "SELECT * FROM recruiters ORDER BY recruiter_id ASC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    private Recruiter mapRow(ResultSet rs) throws SQLException {
        return new Recruiter(
                rs.getInt("recruiter_id"),
                rs.getString("name"),
                rs.getString("company"),
                rs.getString("designation")
        );
    }
}
