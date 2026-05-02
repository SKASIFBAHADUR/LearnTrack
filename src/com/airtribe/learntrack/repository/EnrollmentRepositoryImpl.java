package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.util.ArrayList;

public class EnrollmentRepositoryImpl implements EnrollmentRepository {

    private final ArrayList<Enrollment> enrollmentArrayList = new ArrayList<>();

    @Override
    public Enrollment addEnrollment(Enrollment enrollment) {
        enrollmentArrayList.add(enrollment);
        return enrollment;
    }

    @Override
    public ArrayList<Enrollment> viewALlEnrollments() {
        return new ArrayList<>(enrollmentArrayList);
    }

    @Override
    public Enrollment viewStudentEnrollById(int id) {
        for (Enrollment enrollment : enrollmentArrayList) {
            if (enrollment.getStudentId() == id) {
                return enrollment;
            }
        }
        return null;
    }

    @Override
    public Enrollment updateStatus(int id, String status) {
        for (Enrollment enrollment : enrollmentArrayList) {
            if (enrollment.getEnrollmentId() == id) {
                enrollment.setEnrollmentStatus(EnrollmentStatus.valueOf(status.toUpperCase()));
                return enrollment;
            }
        }
        return null;
    }

    @Override
    public Enrollment updateDetails(int enrollmentId, int studentId, int courseId) {
        for (Enrollment enrollment : enrollmentArrayList) {
            if (enrollment.getEnrollmentId() == enrollmentId) {
                enrollment.setStudentId(studentId);
                enrollment.setCourseId(courseId);
                return enrollment;
            }
        }
        return null;
    }
}
