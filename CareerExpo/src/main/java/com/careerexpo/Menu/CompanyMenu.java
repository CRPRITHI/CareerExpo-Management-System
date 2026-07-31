package com.careerexpo.Menu;

import com.careerexpo.model.Company;
import com.careerexpo.service.CompanyService;
import com.careerexpo.util.InputUtil;

import java.util.List;

public class CompanyMenu {

    private final CompanyService companyService = new CompanyService();

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n========== COMPANY MENU ==========");
            System.out.println("1. Add Company");
            System.out.println("2. View All Companies");
            System.out.println("3. Search Company");
            System.out.println("4. Update Company");
            System.out.println("5. Delete Company");
            System.out.println("0. Back");

            choice = InputUtil.getInt("Enter Choice: ");

            switch (choice) {

                case 1:

                    Company company = new Company();

                    company.setCompanyName(
                            InputUtil.getString("Company Name: "));
                    company.setHrName(
                            InputUtil.getString("HR Name: "));
                    company.setEmail(
                            InputUtil.getString("Email: "));
                    company.setPhone(
                            InputUtil.getString("Phone: "));
                    company.setLocation(
                            InputUtil.getString("Location: "));

                    if (companyService.addCompany(company))
                        System.out.println("Company Added Successfully.");
                    else
                        System.out.println("Failed to Add Company.");

                    break;

                case 2:

                    List<Company> companies =
                            companyService.getAllCompanies();

                    if (companies.isEmpty()) {

                        System.out.println("No Companies Found.");

                    } else {

                        for (Company c : companies) {

                            System.out.println("----------------------------");
                            System.out.println(c);

                        }

                    }

                    break;

                case 3:

                    int searchId =
                            InputUtil.getInt("Enter Company ID: ");

                    Company searchCompany =
                            companyService.getCompanyById(searchId);

                    if (searchCompany != null)
                        System.out.println(searchCompany);
                    else
                        System.out.println("Company Not Found.");

                    break;

                case 4:

                    Company updateCompany = new Company();

                    updateCompany.setCompanyId(
                            InputUtil.getInt("Company ID: "));
                    updateCompany.setCompanyName(
                            InputUtil.getString("Company Name: "));
                    updateCompany.setHrName(
                            InputUtil.getString("HR Name: "));
                    updateCompany.setEmail(
                            InputUtil.getString("Email: "));
                    updateCompany.setPhone(
                            InputUtil.getString("Phone: "));
                    updateCompany.setLocation(
                            InputUtil.getString("Location: "));

                    if (companyService.updateCompany(updateCompany))
                        System.out.println("Company Updated Successfully.");
                    else
                        System.out.println("Company Update Failed.");

                    break;

                case 5:

                    int deleteId =
                            InputUtil.getInt("Enter Company ID: ");

                    if (companyService.deleteCompany(deleteId))
                        System.out.println("Company Deleted Successfully.");
                    else
                        System.out.println("Company Not Found.");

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