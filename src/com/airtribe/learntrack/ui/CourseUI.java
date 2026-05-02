package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

public class CourseUI {
    private final Scanner sc;
    private final CourseService courseService;

    public CourseUI(Scanner sc, CourseService courseService) {
        this.sc = sc;
        this.courseService = courseService;
    }

    public void addCourse() {
        try {
            System.out.print("Enter course name: ");
            String courseName = sc.nextLine();
            InputValidator.validateCourseName(courseName);

            System.out.print("Enter description: ");
            String description = sc.nextLine();
            InputValidator.validateCourseDescription(description);

            System.out.print("Enter duration in weeks: ");
            int durationInWeeks = Integer.parseInt(sc.nextLine());
            InputValidator.validatedurationInWeeks(durationInWeeks);

            System.out.print("Is course active (true/false): ");
            boolean active = Boolean.parseBoolean(sc.nextLine());
            
            Course course = courseService.addCourse(courseName, description, durationInWeeks, active);
            System.out.println("Course added successfully: " + course);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for duration.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllCourses() {
        ArrayList<Course> courses = courseService.viewAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.println("\n--- All Courses ---");
            for (Course course : courses) {
                System.out.println(course);
            }
        }
    }

    public void findCoursebyId() {
        try {
            System.out.print("Enter Course ID: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);
            Course course = courseService.findCourseById(id);
            System.out.println(course);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deActivateCourse() {
        try {
            System.out.print("Enter Course ID to deactivate: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);
            Course course = courseService.deActivateCourse(id);
            System.out.println("Course deactivated: " + course);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateCourse() {
        try {
            System.out.print("Enter Course ID: ");
            int id = Integer.parseInt(sc.nextLine());
            InputValidator.validateId(id);

            System.out.print("Enter new name (or press Enter to skip): ");
            String name = sc.nextLine();
            if (!name.isEmpty()) {
                InputValidator.validateCourseName(name);
            } else {
                name = null;
            }

            System.out.print("Enter new description (or press Enter to skip): ");
            String description = sc.nextLine();
            if (!description.isEmpty()) {
                InputValidator.validateCourseDescription(description);
            } else {
                description = null;
            }

            System.out.print("Enter new duration in weeks (or press Enter to skip): ");
            String input = sc.nextLine();
            Integer durationInWeeks = null;
            if (!input.isEmpty()) {
                durationInWeeks = Integer.parseInt(input);
                InputValidator.validatedurationInWeeks(durationInWeeks);
            }

            Course course = courseService.updateCourse(id, name, description, durationInWeeks);
            System.out.println("Course updated: " + course);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
