package com.careerexpo.model;


import java.util.Set;



public class Job {

    private int jobId;
    private int companyId;
    private String jobTitle;
    private double salary;
    private String location;
    private String eligibility;

    private Set<String> requiredSkills;
private int minExperience;

    public Job() {
    }

    public Job(int jobId, int companyId, String jobTitle,
               double salary, String location, String eligibility) {

        this.jobId = jobId;
        this.companyId = companyId;
        this.jobTitle = jobTitle;
        this.salary = salary;
        this.location = location;
        this.eligibility = eligibility;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getEligibility() {
        return eligibility;
    }

    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }

    public Set<String> getRequiredSkills() {
    return requiredSkills;
}

public void setRequiredSkills(Set<String> requiredSkills) {
    this.requiredSkills = requiredSkills;
}

public int getMinExperience() {
    return minExperience;
}

public void setMinExperience(int minExperience) {
    this.minExperience = minExperience;
}

    @Override
    public String toString() {
        return "Job{" +
                "jobId=" + jobId +
                ", companyId=" + companyId +
                ", jobTitle='" + jobTitle + '\'' +
                ", salary=" + salary +
                ", location='" + location + '\'' +
                ", eligibility='" + eligibility + '\'' +
                '}';
    }
}