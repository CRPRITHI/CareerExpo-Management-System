package com.careerexpo.service;

import com.careerexpo.dao.CompanyDAO;
import com.careerexpo.model.Company;

import java.util.List;

public class CompanyService {

    private final CompanyDAO companyDAO = new CompanyDAO();

    // Add Company
    public boolean addCompany(Company company) {
        return companyDAO.addCompany(company);
    }

    // View All Companies
    public List<Company> getAllCompanies() {
        return companyDAO.getAllCompanies();
    }

    // Search Company
    public Company getCompanyById(int companyId) {
        return companyDAO.getCompanyById(companyId);
    }

    // Update Company
    public boolean updateCompany(Company company) {
        return companyDAO.updateCompany(company);
    }

    // Delete Company
    public boolean deleteCompany(int companyId) {
        return companyDAO.deleteCompany(companyId);
    }
}