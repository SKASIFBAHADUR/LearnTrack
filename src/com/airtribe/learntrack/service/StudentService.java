package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch, boolean active) {
        InputValidator.validateFirstName(firstName);
        InputValidator.validateEmail(email);
        InputValidator.validateLastName(lastName);
        InputValidator.validateBatch(batch);
        int id = IdGenerator.idGenerator();
        Student student = new Student(id, firstName, lastName, email, batch, active);
        return studentRepository.save(student);
    }

    public ArrayList<Student> viewAllStudents() {
        return studentRepository.retrieveAllStudents();
    }

    public Student getStudentById(int id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student not found with id: " + id);
        }
        return student;
    }

    public Student deactivateStudent(int id) {
        Student student = getStudentById(id);
        if (!student.isActive()) {
            throw new InvalidInputException("Student is already inactive");
        }
        student.setActive(false);
        return student;
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch) {
        Student student = getStudentById(id);

        if (firstName != null && !firstName.isEmpty()) {
            student.setFirstName(firstName);
        }
        if (lastName != null && !lastName.isEmpty()) {
            student.setLastName(lastName);
        }
        if (email != null && !email.isEmpty()) {
            student.setEmail(email);
        }
        if (batch != null && !batch.isEmpty()) {
            student.setBatch(batch);
        }
        return student;
    }
}