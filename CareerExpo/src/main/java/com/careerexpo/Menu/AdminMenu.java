package com.careerexpo.Menu;

import com.careerexpo.util.InputUtil;

public class AdminMenu {

    private final StudentMenu studentMenu = new StudentMenu();
    private final CompanyMenu companyMenu = new CompanyMenu();
    private final JobMenu jobMenu = new JobMenu();
    private final RegistrationMenu registrationMenu = new RegistrationMenu();
    private final InterviewMenu interviewMenu = new InterviewMenu();

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("      CAREER EXPO MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Student Management");
            System.out.println("2. Company Management");
            System.out.println("3. Job Management");
            System.out.println("4. Registration Management");
            System.out.println("5. Interview Management");
            System.out.println("0. Exit");
            System.out.println("======================================");

            choice = InputUtil.getInt("Enter Choice: ");

            switch (choice) {

                case 1:
                    studentMenu.showMenu();
                    break;

                case 2:
                    companyMenu.showMenu();
                    break;

                case 3:
                    jobMenu.showMenu();
                    break;

                case 4:
                    registrationMenu.showMenu();
                    break;

                case 5:
                    interviewMenu.showMenu();
                    break;

                case 0:
                    System.out.println("Thank You for Using Career Expo System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 0);

        InputUtil.closeScanner();
    }
}