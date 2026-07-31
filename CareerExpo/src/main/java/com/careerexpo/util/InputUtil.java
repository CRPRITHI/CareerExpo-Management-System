package com.careerexpo.util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner scanner = new Scanner(System.in);

    private InputUtil() {
        // Prevent object creation
    }

    public static String getString(String message) {

        System.out.print(message);
        return scanner.nextLine().trim();

    }

    public static int getInt(String message) {

        while (true) {

            try {

                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a valid integer.");

            }

        }

    }

    public static double getDouble(String message) {

        while (true) {

            try {

                System.out.print(message);
                return Double.parseDouble(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a valid number.");

            }

        }

    }

    public static void closeScanner() {

        scanner.close();

    }

}