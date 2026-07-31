package com.careerexpo.service;

import com.careerexpo.dao.RegistrationDAO;
import com.careerexpo.model.Registration;

import java.util.List;

public class RegistrationService {

    private final RegistrationDAO registrationDAO = new RegistrationDAO();

    // Add Registration
    public boolean addRegistration(Registration registration) {
        return registrationDAO.addRegistration(registration);
    }

    // View All Registrations
    public List<Registration> getAllRegistrations() {
        return registrationDAO.getAllRegistrations();
    }

    // Search Registration
    public Registration getRegistrationById(int registrationId) {
        return registrationDAO.getRegistrationById(registrationId);
    }

    // Delete Registration
    public boolean deleteRegistration(int registrationId) {
        return registrationDAO.deleteRegistration(registrationId);
    }
}