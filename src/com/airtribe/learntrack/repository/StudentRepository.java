package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;

public interface StudentRepository {
    Student save(Student student);
    Student findById(int id);
    ArrayList<Student> retrieveAllStudents();
}
