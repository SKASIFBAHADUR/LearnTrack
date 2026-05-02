package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;

import java.util.ArrayList;

public interface EnrollmentRepository {
    Enrollment addEnrollment(Enrollment enrollment);
    ArrayList<Enrollment> viewALlEnrollments();
    Enrollment viewStudentEnrollById(int id);
    Enrollment updateStatus(int id, String status);
    Enrollment updateDetails(int enrollmentId, int studentId, int courseId);
}
