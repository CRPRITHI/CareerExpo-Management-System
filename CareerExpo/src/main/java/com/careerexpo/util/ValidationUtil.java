package com.careerexpo.util;

import com.careerexpo.exception.InvalidDataException;

public class ValidationUtil {

    private ValidationUtil() {
        // Prevent object creation
    }

    // Validate Name
    public static void validateName(String name)
            throws InvalidDataException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Name cannot be empty.");
        }
    }

    // Validate Email
    public static void validateEmail(String email)
            throws InvalidDataException {

        if (email == null ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new InvalidDataException("Invalid email address.");
        }
    }

    // Validate Phone Number
    public static void validatePhone(String phone)
            throws InvalidDataException {

        if (phone == null || !phone.matches("\\d{10}")) {

            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits.");
        }
    }

    // Validate Graduation Year
    public static void validateGraduationYear(int year)
            throws InvalidDataException {

        if (year < 2020 || year > 2035) {

            throw new InvalidDataException(
                    "Graduation year must be between 2020 and 2035.");
        }
    }

    // Validate Salary
    public static void validateSalary(double salary)
            throws InvalidDataException {

        if (salary < 0) {

            throw new InvalidDataException(
                    "Salary cannot be negative.");
        }
    }

}