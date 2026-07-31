package com.careerexpo.model;

import java.sql.Date;

public class Registration {

    private int registrationId;
    private int studentId;
    private int jobId;
    private Date registrationDate;

    public Registration() {
    }

    public Registration(int registrationId, int studentId,
                        int jobId, Date registrationDate) {

        this.registrationId = registrationId;
        this.studentId = studentId;
        this.jobId = jobId;
        this.registrationDate = registrationDate;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    @Override
    public String toString() {

        return "Registration{" +
                "registrationId=" + registrationId +
                ", studentId=" + studentId +
                ", jobId=" + jobId +
                ", registrationDate=" + registrationDate +
                '}';
    }
}