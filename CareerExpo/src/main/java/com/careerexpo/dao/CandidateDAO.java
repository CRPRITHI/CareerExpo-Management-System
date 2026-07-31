package com.careerexpo.dao;


import com.careerexpo.model.Candidate;
import com.careerexpo.config.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Data access object for the `candidates` table.
 * Every method declares SQLException so calling service code decides
 * how to translate it into a domain-level CareerExpoException.
 */
public class CandidateDAO {

    public int insert(Candidate c) throws SQLException {
        String sql = "INSERT INTO candidates " +
                "(token_number, name, email, phone, skills, experience_years, resume_score, status, registered_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, c.getTokenNumber());
            ps.setString(2, c.getName());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getPhone());
            ps.setString(5, String.join(",", c.getSkills()));
            ps.setInt(6, c.getExperienceYears());
            ps.setDouble(7, c.getResumeScore());
            ps.setString(8, c.getStatus().name());
            ps.setTimestamp(9, Timestamp.valueOf(c.getRegisteredAt()));

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int generatedId = keys.getInt(1);
                    c.setCandidateId(generatedId);
                    return generatedId;
                }
            }
        }
        return -1;
    }

    public void updateStatusAndScore(int candidateId, Candidate.Status status, double score) throws SQLException {
        String sql = "UPDATE candidates SET status = ?, resume_score = ? WHERE candidate_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setDouble(2, score);
            ps.setInt(3, candidateId);
            ps.executeUpdate();
        }
    }

    public void updateStatus(int candidateId, Candidate.Status status) throws SQLException {
        String sql = "UPDATE candidates SET status = ? WHERE candidate_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setInt(2, candidateId);
            ps.executeUpdate();
        }
    }

    public void delete(int candidateId) throws SQLException {
        String sql = "DELETE FROM candidates WHERE candidate_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, candidateId);
            ps.executeUpdate();
        }
    }

    public Candidate findById(int candidateId) throws SQLException {
        String sql = "SELECT * FROM candidates WHERE candidate_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, candidateId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public Candidate findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM candidates WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public List<Candidate> findAll() throws SQLException {
        List<Candidate> result = new ArrayList<>();
        String sql = "SELECT * FROM candidates ORDER BY token_number ASC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    public List<Candidate> findByStatus(Candidate.Status status) throws SQLException {
        List<Candidate> result = new ArrayList<>();
        String sql = "SELECT * FROM candidates WHERE status = ? ORDER BY token_number ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        }
        return result;
    }

    public int getMaxTokenNumber() throws SQLException {
        String sql = "SELECT MAX(token_number) AS max_token FROM candidates";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("max_token");
            }
        }
        return 0;
    }

    private Candidate mapRow(ResultSet rs) throws SQLException {
        String skillsCsv = rs.getString("skills");
        Set<String> skills = new LinkedHashSet<>();
        if (skillsCsv != null && !skillsCsv.isBlank()) {
            skills.addAll(Arrays.asList(skillsCsv.split(",")));
        }
        Timestamp ts = rs.getTimestamp("registered_at");
        LocalDateTime registeredAt = ts != null ? ts.toLocalDateTime() : LocalDateTime.now();

        return new Candidate(
                rs.getInt("candidate_id"),
                rs.getInt("token_number"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone"),
                skills,
                rs.getInt("experience_years"),
                rs.getDouble("resume_score"),
                Candidate.Status.valueOf(rs.getString("status")),
                registeredAt
        );
    }
}
