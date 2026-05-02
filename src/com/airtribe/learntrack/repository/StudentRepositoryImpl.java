package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;

public class StudentRepositoryImpl implements StudentRepository{
    private final ArrayList<Student> studentArrayList=new ArrayList<>();

    @Override
    public Student save(Student student){
        studentArrayList.add(student);
        return student;
    }

    @Override
    public ArrayList<Student> retrieveAllStudents() {
        return new ArrayList<>(studentArrayList);
    }

    @Override
    public Student findById(int id) {
        for(Student student:studentArrayList){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }
}
