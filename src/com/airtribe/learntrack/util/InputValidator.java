package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {

    public static void validateFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new InvalidInputException("Invalid first name: cannot be empty");
        }
    }

    public static void validateLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new InvalidInputException("Invalid last name: cannot be empty");
        }
    }

    public static void validateEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new InvalidInputException("Invalid email: must contain @");
        }
    }

    public static void validateBatch(String batch) {
        if (batch == null || batch.trim().isEmpty()) {
            throw new InvalidInputException("Invalid batch: cannot be empty");
        }
    }

    public static void validateId(int id) {
        if (id <= 0) {
            throw new InvalidInputException("Invalid ID: must be greater than zero");
        }
    }

    public static void validateCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new InvalidInputException("Invalid course name: cannot be empty");
        }
    }

    public static void validateCourseDescription(String courseDescription) {
        if (courseDescription == null || courseDescription.trim().isEmpty()) {
            throw new InvalidInputException("Invalid course description: cannot be empty");
        }
    }

    public static void validatedurationInWeeks(Integer durationInWeeks) {
        if (durationInWeeks == null || durationInWeeks <= 0) {
            throw new InvalidInputException("Invalid duration: must be greater than zero");
        }
    }

    public static void validateStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new InvalidInputException("Invalid status: cannot be empty");
        }
    }
}
