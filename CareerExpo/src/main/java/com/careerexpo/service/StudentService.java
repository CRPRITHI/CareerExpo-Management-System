package com.careerexpo.service;

import com.careerexpo.dao.StudentDAO;
import com.careerexpo.model.Student;

import java.util.List;

public class StudentService {

    private final StudentDAO studentDAO = new StudentDAO();

    // Add Student
    public boolean addStudent(Student student) {
        return studentDAO.addStudent(student);
    }

    // View All Students
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    // Search Student
    public Student getStudentById(int studentId) {
        return studentDAO.getStudentById(studentId);
    }

    // Update Student
    public boolean updateStudent(Student student) {
        return studentDAO.updateStudent(student);
    }

    // Delete Student
    public boolean deleteStudent(int studentId) {
        return studentDAO.deleteStudent(studentId);
    }
}