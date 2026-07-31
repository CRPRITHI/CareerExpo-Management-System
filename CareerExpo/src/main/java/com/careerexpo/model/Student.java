package com.careerexpo.model;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private String phone;
    private String college;
    private String department;
    private int graduationYear;

    public Student() {
    }

    public Student(int studentId, String name, String email,
                   String phone, String college,
                   String department, int graduationYear) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.college = college;
        this.department = department;
        this.graduationYear = graduationYear;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", college='" + college + '\'' +
                ", department='" + department + '\'' +
                ", graduationYear=" + graduationYear +
                '}';
    }
}