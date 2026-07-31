package com.careerexpo.Menu;

import com.careerexpo.model.Student;
import com.careerexpo.service.StudentService;
import com.careerexpo.util.InputUtil;

import java.util.List;

public class StudentMenu {

    private final StudentService studentService = new StudentService();

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n========== STUDENT MENU ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Back");

            choice = InputUtil.getInt("Enter Choice: ");

            switch (choice) {

                case 1:

                    Student student = new Student();

                    student.setName(InputUtil.getString("Name: "));
                    student.setEmail(InputUtil.getString("Email: "));
                    student.setPhone(InputUtil.getString("Phone: "));
                    student.setCollege(InputUtil.getString("College: "));
                    student.setDepartment(InputUtil.getString("Department: "));
                    student.setGraduationYear(
                            InputUtil.getInt("Graduation Year: "));

                    if (studentService.addStudent(student))
                        System.out.println("Student Added Successfully.");
                    else
                        System.out.println("Failed to Add Student.");

                    break;

                case 2:

                    List<Student> students = studentService.getAllStudents();

                    if (students.isEmpty()) {

                        System.out.println("No Students Found.");

                    } else {

                        for (Student s : students) {

                            System.out.println("----------------------------");
                            System.out.println(s);

                        }

                    }

                    break;

                case 3:

                    int searchId =
                            InputUtil.getInt("Enter Student ID: ");

                    Student searchStudent =
                            studentService.getStudentById(searchId);

                    if (searchStudent != null)
                        System.out.println(searchStudent);
                    else
                        System.out.println("Student Not Found.");

                    break;

                case 4:

                    Student updateStudent = new Student();

                    updateStudent.setStudentId(
                            InputUtil.getInt("Student ID: "));
                    updateStudent.setName(
                            InputUtil.getString("Name: "));
                    updateStudent.setEmail(
                            InputUtil.getString("Email: "));
                    updateStudent.setPhone(
                            InputUtil.getString("Phone: "));
                    updateStudent.setCollege(
                            InputUtil.getString("College: "));
                    updateStudent.setDepartment(
                            InputUtil.getString("Department: "));
                    updateStudent.setGraduationYear(
                            InputUtil.getInt("Graduation Year: "));

                    if (studentService.updateStudent(updateStudent))
                        System.out.println("Student Updated Successfully.");
                    else
                        System.out.println("Student Update Failed.");

                    break;

                case 5:

                    int deleteId =
                            InputUtil.getInt("Enter Student ID: ");

                    if (studentService.deleteStudent(deleteId))
                        System.out.println("Student Deleted Successfully.");
                    else
                        System.out.println("Student Not Found.");

                    break;

                case 0:

                    System.out.println("Returning to Admin Menu...");
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 0);

    }

}