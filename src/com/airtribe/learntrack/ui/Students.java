package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

public class Students {
    private final Scanner sc;
    private final StudentService studentService;

    public Students(Scanner sc, StudentService studentService) {
        this.sc = sc;
        this.studentService = studentService;
    }

    public void takingInput() {
        try {
            System.out.print("Enter first name: ");
            String firstname = sc.nextLine();
            InputValidator.validateFirstName(firstname);

            System.out.print("Enter last name: ");
            String lastname = sc.nextLine();
            InputValidator.validateLastName(lastname);

            System.out.print("Enter email: ");
            String email = sc.nextLine();
            InputValidator.validateEmail(email);

            System.out.print("Enter batch: ");
            String batch = sc.nextLine();
            InputValidator.validateBatch(batch);

            System.out.print("Is student active (true/false): ");
            boolean active = Boolean.parseBoolean(sc.nextLine());

            Student student = studentService.addStudent(firstname, lastname, email, batch, active);
            System.out.println("Student added successfully: " + student);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllStudents() {
        ArrayList<Student> allStudents = studentService.viewAllStudents();
        if (allStudents.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\n--- All Students ---");
            for (Student student : allStudents) {
                System.out.println(student);
            }
        }
    }

    public void getStudentById() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);
            Student student = studentService.getStudentById(id);
            System.out.println(student);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deActivateStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);
            Student student = studentService.deactivateStudent(id);
            System.out.println("Student deactivated: " + student);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateDetails() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);

            System.out.print("Enter new first name (or press Enter to skip): ");
            String firstName = sc.nextLine();
            if (!firstName.isEmpty()) {
                InputValidator.validateFirstName(firstName);
            } else {
                firstName = null;
            }

            System.out.print("Enter new last name (or press Enter to skip): ");
            String lastName = sc.nextLine();
            if (!lastName.isEmpty()) {
                InputValidator.validateLastName(lastName);
            } else {
                lastName = null;
            }

            System.out.print("Enter new email (or press Enter to skip): ");
            String email = sc.nextLine();
            if (!email.isEmpty()) {
                InputValidator.validateEmail(email);
            } else {
                email = null;
            }

            System.out.print("Enter new batch (or press Enter to skip): ");
            String batch = sc.nextLine();
            if (!batch.isEmpty()) {
                InputValidator.validateBatch(batch);
            } else {
                batch = null;
            }

            Student student = studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("Student updated: " + student);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
