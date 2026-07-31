package com.careerexpo.Menu;

import com.careerexpo.model.Registration;
import com.careerexpo.service.RegistrationService;
import com.careerexpo.util.InputUtil;

import java.sql.Date;
import java.util.List;

public class RegistrationMenu {

    private final RegistrationService registrationService =
            new RegistrationService();

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n========== REGISTRATION MENU ==========");
            System.out.println("1. Register Student");
            System.out.println("2. View All Registrations");
            System.out.println("3. Search Registration");
            System.out.println("4. Delete Registration");
            System.out.println("0. Back");

            choice = InputUtil.getInt("Enter Choice: ");

            switch (choice) {

                case 1:

                    Registration registration = new Registration();

                    registration.setStudentId(
                            InputUtil.getInt("Student ID: "));

                    registration.setJobId(
                            InputUtil.getInt("Job ID: "));

                    registration.setRegistrationDate(
                            Date.valueOf(
                                    InputUtil.getString(
                                            "Registration Date (yyyy-mm-dd): "
                                    )));

                    if (registrationService.addRegistration(registration))
                        System.out.println("Registration Successful.");
                    else
                        System.out.println("Registration Failed.");

                    break;

                case 2:

                    List<Registration> registrations =
                            registrationService.getAllRegistrations();

                    if (registrations.isEmpty()) {

                        System.out.println("No Registrations Found.");

                    } else {

                        for (Registration r : registrations) {

                            System.out.println("----------------------------");
                            System.out.println(r);

                        }

                    }

                    break;

                case 3:

                    int searchId =
                            InputUtil.getInt("Registration ID: ");

                    Registration searchRegistration =
                            registrationService.getRegistrationById(searchId);

                    if (searchRegistration != null)
                        System.out.println(searchRegistration);
                    else
                        System.out.println("Registration Not Found.");

                    break;

                case 4:

                    int deleteId =
                            InputUtil.getInt("Registration ID: ");

                    if (registrationService.deleteRegistration(deleteId))
                        System.out.println("Registration Deleted Successfully.");
                    else
                        System.out.println("Registration Not Found.");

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