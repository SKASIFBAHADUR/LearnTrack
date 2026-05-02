package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository){
        this.courseRepository=courseRepository;
    }

    public Course addCourse(String courseName, String description, Integer durationInWeeks, boolean active){
        int id = IdGenerator.courseIdGenerator();
        Course course = new Course(id, courseName, description, durationInWeeks, active);
        return courseRepository.save(course);
    }

    public ArrayList<Course> viewAllCourses(){
        return courseRepository.viewAllCourses();
    }

    public Course findCourseById(int id) {
        Course course = courseRepository.findCourseById(id);
        if(course == null){
            throw new EntityNotFoundException("Course not found with id: " + id);
        }
        return course;
    }

    public Course deActivateCourse(int id){
        Course course = findCourseById(id);
        course.setActive(false);
        return course;
    }

    public Course updateCourse(int id, String name, String description, Integer durationInWeeks) {
        Course course = findCourseById(id);

        if(name != null && !name.isEmpty()){
            course.setCourseName(name);
        }

        if(description != null && !description.isEmpty()){
            course.setDescription(description);
        }

        if(durationInWeeks != null){
            course.setDurationInWeeks(durationInWeeks);
        }
        return course;
    }
}
