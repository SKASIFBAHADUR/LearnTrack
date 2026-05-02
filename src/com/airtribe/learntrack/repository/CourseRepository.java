package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;

import java.util.ArrayList;

public interface CourseRepository {
    Course save(Course course);
    ArrayList<Course> viewAllCourses();
    Course findCourseById(int id);
}
