package com.careerexpo.dao;


import com.careerexpo.model.Company;
import com.careerexpo.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompanyDAO {

    // Add Company
    public boolean addCompany(Company company) {

        String sql = "INSERT INTO companies(company_name, hr_name, email, phone, location) VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, company.getCompanyName());
            ps.setString(2, company.getHrName());
            ps.setString(3, company.getEmail());
            ps.setString(4, company.getPhone());
            ps.setString(5, company.getLocation());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Companies
    public List<Company> getAllCompanies() {

        List<Company> companies = new ArrayList<>();

        String sql = "SELECT * FROM companies";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Company company = new Company();

                company.setCompanyId(rs.getInt("company_id"));
                company.setCompanyName(rs.getString("company_name"));
                company.setHrName(rs.getString("hr_name"));
                company.setEmail(rs.getString("email"));
                company.setPhone(rs.getString("phone"));
                company.setLocation(rs.getString("location"));

                companies.add(company);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return companies;
    }

    // Search Company By ID
    public Company getCompanyById(int companyId) {

        String sql = "SELECT * FROM companies WHERE company_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, companyId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Company company = new Company();

                company.setCompanyId(rs.getInt("company_id"));
                company.setCompanyName(rs.getString("company_name"));
                company.setHrName(rs.getString("hr_name"));
                company.setEmail(rs.getString("email"));
                company.setPhone(rs.getString("phone"));
                company.setLocation(rs.getString("location"));

                return company;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update Company
    public boolean updateCompany(Company company) {

        String sql = "UPDATE companies SET company_name=?, hr_name=?, email=?, phone=?, location=? WHERE company_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, company.getCompanyName());
            ps.setString(2, company.getHrName());
            ps.setString(3, company.getEmail());
            ps.setString(4, company.getPhone());
            ps.setString(5, company.getLocation());
            ps.setInt(6, company.getCompanyId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Company
    public boolean deleteCompany(int companyId) {

        String sql = "DELETE FROM companies WHERE company_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, companyId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
