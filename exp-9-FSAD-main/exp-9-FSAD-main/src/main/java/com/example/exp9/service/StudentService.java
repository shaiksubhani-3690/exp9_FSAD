package com.example.exp9.service;

import com.example.exp9.model.Student;
import com.example.exp9.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public Student getStudentById(int id) {

        if (id == 1) {
            return new Student(1, "Tharun", "CSE");
        } else {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }
    }
}