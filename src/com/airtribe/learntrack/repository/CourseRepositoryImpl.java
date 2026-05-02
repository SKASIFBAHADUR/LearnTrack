package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;

import java.util.ArrayList;

public class CourseRepositoryImpl implements CourseRepository{
    private final ArrayList<Course> coursesArrayList=new ArrayList<>();

    @Override
    public Course save(Course course) {
        coursesArrayList.add(course);
        return course;
    }

    @Override
    public ArrayList<Course> viewAllCourses() {
        return new ArrayList<>(coursesArrayList);
    }

    @Override
    public Course findCourseById(int id) {
        for(Course course:coursesArrayList){
            if(course.getId()==id){
                return course;
            }
        }
        return null;
    }
}
