package com.careerexpo.Menu;

import com.careerexpo.model.Job;
import com.careerexpo.service.JobService;
import com.careerexpo.util.InputUtil;

import java.util.List;

public class CompanyDashboard {

    private final JobService jobService = new JobService();

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n========== COMPANY DASHBOARD ==========");
            System.out.println("1. Add Job");
            System.out.println("2. View All Jobs");
            System.out.println("3. Update Job");
            System.out.println("4. Delete Job");
            System.out.println("5. Search Job");
            System.out.println("6. Logout");

            choice = InputUtil.getInt("Enter Choice: ");

            switch (choice) {

                case 1:

                    Job job = new Job();

                    job.setCompanyId(
                            InputUtil.getInt("Company ID: "));

                    job.setJobTitle(
                            InputUtil.getString("Job Title: "));

                    job.setSalary(
                            InputUtil.getDouble("Salary: "));

                    job.setLocation(
                            InputUtil.getString("Location: "));

                    job.setEligibility(
                            InputUtil.getString("Eligibility: "));

                    if (jobService.addJob(job))
                        System.out.println("Job Added Successfully.");
                    else
                        System.out.println("Failed to Add Job.");

                    break;

                case 2:

                    List<Job> jobs = jobService.getAllJobs();

                    if (jobs.isEmpty()) {

                        System.out.println("No Jobs Found.");

                    } else {

                        for (Job j : jobs) {

                            System.out.println("----------------------------");
                            System.out.println(j);

                        }

                    }

                    break;

                case 3:

                    Job updateJob = new Job();

                    updateJob.setJobId(
                            InputUtil.getInt("Job ID: "));

                    updateJob.setCompanyId(
                            InputUtil.getInt("Company ID: "));

                    updateJob.setJobTitle(
                            InputUtil.getString("Job Title: "));

                    updateJob.setSalary(
                            InputUtil.getDouble("Salary: "));

                    updateJob.setLocation(
                            InputUtil.getString("Location: "));

                    updateJob.setEligibility(
                            InputUtil.getString("Eligibility: "));

                    if (jobService.updateJob(updateJob))
                        System.out.println("Job Updated Successfully.");
                    else
                        System.out.println("Job Update Failed.");

                    break;

                case 4:

                    int deleteId =
                            InputUtil.getInt("Job ID: ");

                    if (jobService.deleteJob(deleteId))
                        System.out.println("Job Deleted Successfully.");
                    else
                        System.out.println("Job Not Found.");

                    break;

                case 5:

                    int searchId =
                            InputUtil.getInt("Job ID: ");

                    Job searchJob =
                            jobService.getJobById(searchId);

                    if (searchJob != null)
                        System.out.println(searchJob);
                    else
                        System.out.println("Job Not Found.");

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