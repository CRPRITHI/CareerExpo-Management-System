package com.careerexpo;

import com.careerexpo.Menu.AdminMenu;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   CAREER EXPO MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("Welcome to Career Expo");
        System.out.println();

        AdminMenu adminMenu = new AdminMenu();
        adminMenu.showMenu();

        System.out.println();
        System.out.println("Application Closed Successfully.");

    }

}