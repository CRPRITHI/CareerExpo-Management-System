package com.careerexpo.dao;

import com.careerexpo.model.Registration;
import com.careerexpo.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {

    // Add Registration
    public boolean addRegistration(Registration registration) {

        String sql = "INSERT INTO registrations(student_id, job_id, registration_date) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, registration.getStudentId());
            ps.setInt(2, registration.getJobId());
            ps.setDate(3, registration.getRegistrationDate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Registrations
    public List<Registration> getAllRegistrations() {

        List<Registration> registrations = new ArrayList<>();

        String sql = "SELECT * FROM registrations";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Registration registration = new Registration();

                registration.setRegistrationId(rs.getInt("registration_id"));
                registration.setStudentId(rs.getInt("student_id"));
                registration.setJobId(rs.getInt("job_id"));
                registration.setRegistrationDate(rs.getDate("registration_date"));

                registrations.add(registration);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return registrations;
    }

    // Search Registration By ID
    public Registration getRegistrationById(int registrationId) {

        String sql = "SELECT * FROM registrations WHERE registration_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, registrationId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Registration registration = new Registration();

                registration.setRegistrationId(rs.getInt("registration_id"));
                registration.setStudentId(rs.getInt("student_id"));
                registration.setJobId(rs.getInt("job_id"));
                registration.setRegistrationDate(rs.getDate("registration_date"));

                return registration;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Delete Registration
    public boolean deleteRegistration(int registrationId) {

        String sql = "DELETE FROM registrations WHERE registration_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, registrationId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}