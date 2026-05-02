package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enrollStudentInCourse(int studentId, int courseId, LocalDate date, String status) {
        if (studentRepository.findById(studentId) == null) {
            throw new EntityNotFoundException("Student with id " + studentId + " not found");
        }
        if (courseRepository.findCourseById(courseId) == null) {
            throw new EntityNotFoundException("Course with id " + courseId + " not found");
        }

        ArrayList<Enrollment> all = enrollmentRepository.viewALlEnrollments();
        for (Enrollment e : all) {
            if (e.getStudentId() == studentId && e.getCourseId() == courseId) {
                throw new InvalidInputException("Student is already enrolled in this course");
            }
        }

        int enrollmentId = IdGenerator.enrollmentIdGenerator();
        EnrollmentStatus enrollmentStatus;
        try {
            enrollmentStatus = EnrollmentStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException("Invalid status. Use ACTIVE, COMPLETED, or CANCELLED.");
        }

        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, date, enrollmentStatus);
        return enrollmentRepository.addEnrollment(enrollment);
    }

    public ArrayList<Enrollment> viewAllEnrollments() {
        return enrollmentRepository.viewALlEnrollments();
    }

    public Enrollment viewStudentEnrollById(int id) {
        Enrollment enrollment = enrollmentRepository.viewStudentEnrollById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment not found for student id " + id);
        }
        return enrollment;
    }

    public Enrollment updateStatus(int id, String status) {
        try {
            EnrollmentStatus.valueOf(status.toUpperCase());
            Enrollment updated = enrollmentRepository.updateStatus(id, status.toUpperCase());
            if (updated == null) {
                throw new EntityNotFoundException("Enrollment not found");
            }
            return updated;
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException("Invalid status provided");
        }
    }

    public Enrollment updateDetails(int enrollmentId, int studentId, int courseId) {
        if (studentRepository.findById(studentId) == null) {
            throw new EntityNotFoundException("Student not found");
        }
        if (courseRepository.findCourseById(courseId) == null) {
            throw new EntityNotFoundException("Course not found");
        }
        Enrollment updated = enrollmentRepository.updateDetails(enrollmentId, studentId, courseId);
        if (updated == null) {
            throw new EntityNotFoundException("Enrollment not found");
        }
        return updated;
    }
}
