package com.careerexpo.Menu;

import com.careerexpo.model.Job;
import com.careerexpo.model.Registration;
import com.careerexpo.service.JobService;
import com.careerexpo.service.RegistrationService;
import com.careerexpo.util.InputUtil;

import java.sql.Date;
import java.util.List;

public class StudentDashboard {

    private final JobService jobService = new JobService();
    private final RegistrationService registrationService =
            new RegistrationService();

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n========== STUDENT DASHBOARD ==========");
            System.out.println("1. View All Jobs");
            System.out.println("2. Search Jobs by Location");
            System.out.println("3. Search Jobs by Eligibility");
            System.out.println("4. Search Jobs by Minimum Salary");
            System.out.println("5. Apply for Job");
            System.out.println("6. Logout");

            choice = InputUtil.getInt("Enter Choice: ");

            switch (choice) {

                case 1:

                    List<Job> jobs = jobService.getAllJobs();

                    if (jobs.isEmpty()) {

                        System.out.println("No Jobs Available.");

                    } else {

                        for (Job job : jobs) {

                            System.out.println("--------------------------------");
                            System.out.println(job);

                        }

                    }

                    break;

                case 2:

                    String location =
                            InputUtil.getString("Enter Location: ");

                    List<Job> locationJobs =
                            jobService.getJobsByLocation(location);

                    if (locationJobs.isEmpty()) {

                        System.out.println("No Jobs Found.");

                    } else {

                        for (Job job : locationJobs) {

                            System.out.println("--------------------------------");
                            System.out.println(job);

                        }

                    }

                    break;

                case 3:

                    String eligibility =
                            InputUtil.getString("Enter Eligibility: ");

                    List<Job> eligibilityJobs =
                            jobService.getJobsByEligibility(eligibility);

                    if (eligibilityJobs.isEmpty()) {

                        System.out.println("No Jobs Found.");

                    } else {

                        for (Job job : eligibilityJobs) {

                            System.out.println("--------------------------------");
                            System.out.println(job);

                        }

                    }

                    break;

                case 4:

                    double salary =
                            InputUtil.getDouble("Minimum Salary: ");

                    List<Job> salaryJobs =
                            jobService.getJobsByMinimumSalary(salary);

                    if (salaryJobs.isEmpty()) {

                        System.out.println("No Jobs Found.");

                    } else {

                        for (Job job : salaryJobs) {

                            System.out.println("--------------------------------");
                            System.out.println(job);

                        }

                    }

                    break;

                case 5:

                    Registration registration = new Registration();

                    registration.setStudentId(
                            InputUtil.getInt("Student ID: "));

                    registration.setJobId(
                            InputUtil.getInt("Job ID: "));

                    registration.setRegistrationDate(
                            new Date(System.currentTimeMillis()));

                    if (registrationService.addRegistration(registration))
                        System.out.println("Job Applied Successfully.");
                    else
                        System.out.println("Application Failed.");

                    break;

                case 6:

                    System.out.println("Logout Successful.");
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 6);

    }

}