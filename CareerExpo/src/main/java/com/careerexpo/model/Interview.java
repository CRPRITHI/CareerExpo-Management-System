package com.careerexpo.model;

import java.sql.Date;

public class Interview {

    private int interviewId;
    private int registrationId;
    private Date interviewDate;
    private String interviewTime;
    private String status;

    public Interview() {
    }

    public Interview(int interviewId, int registrationId,
                     Date interviewDate,
                     String interviewTime,
                     String status) {

        this.interviewId = interviewId;
        this.registrationId = registrationId;
        this.interviewDate = interviewDate;
        this.interviewTime = interviewTime;
        this.status = status;
    }

    public int getInterviewId() {
        return interviewId;
    }

    public void setInterviewId(int interviewId) {
        this.interviewId = interviewId;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public Date getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(Date interviewDate) {
        this.interviewDate = interviewDate;
    }

    public String getInterviewTime() {
        return interviewTime;
    }

    public void setInterviewTime(String interviewTime) {
        this.interviewTime = interviewTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Interview{" +
                "interviewId=" + interviewId +
                ", registrationId=" + registrationId +
                ", interviewDate=" + interviewDate +
                ", interviewTime='" + interviewTime + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}