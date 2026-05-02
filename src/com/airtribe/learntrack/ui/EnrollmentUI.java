package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class EnrollmentUI {
    private final Scanner sc;
    private final EnrollmentService enrollmentService;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public EnrollmentUI(Scanner scanner, EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
        this.sc = scanner;
    }

    public void enrollStudentInCourse() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(studentId);

            System.out.print("Enter Course ID: ");
            int courseId = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(courseId);

            System.out.print("Enter date in (dd-MM-yyyy) format: ");
            String dateString = sc.nextLine();
            LocalDate date;
            try {
                date = LocalDate.parse(dateString, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Using current date instead.");
                date = LocalDate.now();
            }

            System.out.print("Enter status (ACTIVE, COMPLETED, CANCELLED): ");
            String status = sc.nextLine();
            InputValidator.validateStatus(status);

            Enrollment enrollment = enrollmentService.enrollStudentInCourse(studentId, courseId, date, status);
            System.out.println("Enrollment added successfully: " + enrollment);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllEnrollments() {
        ArrayList<Enrollment> enrollments = enrollmentService.viewAllEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        } else {
            System.out.println("\n--- All Enrollments ---");
            for (Enrollment e : enrollments) {
                System.out.println(e);
            }
        }
    }

    public void viewStudentEnrollById() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);
            Enrollment enrollment = enrollmentService.viewStudentEnrollById(id);
            System.out.println(enrollment);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateStatus() {
        try {
            System.out.print("Enter Enrollment ID: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);
            System.out.print("Enter new status (ACTIVE, COMPLETED, CANCELLED): ");
            String status = sc.nextLine();
            Enrollment enrollment = enrollmentService.updateStatus(id, status);
            System.out.println("Status updated: " + enrollment);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateEnrollmentDetails() {
        try {
            System.out.print("Enter Enrollment ID: ");
            int enrollmentId = Integer.parseInt(sc.nextLine());
            
            System.out.print("Enter new Student ID: ");
            int studentId = Integer.parseInt(sc.nextLine());
            
            System.out.print("Enter new Course ID: ");
            int courseId = Integer.parseInt(sc.nextLine());

            Enrollment enrollment = enrollmentService.updateDetails(enrollmentId, studentId, courseId);
            System.out.println("Enrollment details updated: " + enrollment);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numbers for IDs.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
