package com.careerexpo.model;

/**
 * Represents a company representative conducting interviews at the expo.
 */
public class Recruiter {

    private int recruiterId;
    private String name;
    private String company;
    private String designation;

    public Recruiter(String name, String company, String designation) {
        this.name = name;
        this.company = company;
        this.designation = designation;
    }

    public Recruiter(int recruiterId, String name, String company, String designation) {
        this(name, company, designation);
        this.recruiterId = recruiterId;
    }

    public int getRecruiterId() { return recruiterId; }
    public void setRecruiterId(int recruiterId) { this.recruiterId = recruiterId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    @Override
    public String toString() {
        return String.format("[Recruiter #%d] %s (%s, %s)", recruiterId, name, designation, company);
    }
}
