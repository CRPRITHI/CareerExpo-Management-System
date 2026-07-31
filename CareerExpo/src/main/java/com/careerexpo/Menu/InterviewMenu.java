package com.careerexpo.Menu;

import com.careerexpo.model.Interview;
import com.careerexpo.service.InterviewService;
import com.careerexpo.util.InputUtil;

import java.sql.Date;
import java.util.List;

public class InterviewMenu {

    private final InterviewService interviewService =
            new InterviewService();

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n========== INTERVIEW MENU ==========");
            System.out.println("1. Schedule Interview");
            System.out.println("2. View All Interviews");
            System.out.println("3. Search Interview");
            System.out.println("4. Update Interview");
            System.out.println("5. Delete Interview");
            System.out.println("0. Back");

            choice = InputUtil.getInt("Enter Choice: ");

            switch (choice) {

                case 1:

                    Interview interview = new Interview();

                    interview.setRegistrationId(
                            InputUtil.getInt("Registration ID: "));

                    interview.setInterviewDate(
                            Date.valueOf(
                                    InputUtil.getString(
                                            "Interview Date (yyyy-mm-dd): ")));

                    interview.setInterviewTime(
                            InputUtil.getString("Interview Time: "));

                    interview.setStatus(
                            InputUtil.getString("Status: "));

                    if (interviewService.addInterview(interview))
                        System.out.println("Interview Scheduled Successfully.");
                    else
                        System.out.println("Failed to Schedule Interview.");

                    break;

                case 2:

                    List<Interview> interviews =
                            interviewService.getAllInterviews();

                    if (interviews.isEmpty()) {

                        System.out.println("No Interviews Found.");

                    } else {

                        for (Interview i : interviews) {

                            System.out.println("----------------------------");
                            System.out.println(i);

                        }

                    }

                    break;

                case 3:

                    int searchId =
                            InputUtil.getInt("Interview ID: ");

                    Interview searchInterview =
                            interviewService.getInterviewById(searchId);

                    if (searchInterview != null)
                        System.out.println(searchInterview);
                    else
                        System.out.println("Interview Not Found.");

                    break;

                case 4:

                    Interview updateInterview = new Interview();

                    updateInterview.setInterviewId(
                            InputUtil.getInt("Interview ID: "));

                    updateInterview.setRegistrationId(
                            InputUtil.getInt("Registration ID: "));

                    updateInterview.setInterviewDate(
                            Date.valueOf(
                                    InputUtil.getString(
                                            "Interview Date (yyyy-mm-dd): ")));

                    updateInterview.setInterviewTime(
                            InputUtil.getString("Interview Time: "));

                    updateInterview.setStatus(
                            InputUtil.getString("Status: "));

                    if (interviewService.updateInterview(updateInterview))
                        System.out.println("Interview Updated Successfully.");
                    else
                        System.out.println("Interview Update Failed.");

                    break;

                case 5:

                    int deleteId =
                            InputUtil.getInt("Interview ID: ");

                    if (interviewService.deleteInterview(deleteId))
                        System.out.println("Interview Deleted Successfully.");
                    else
                        System.out.println("Interview Not Found.");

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