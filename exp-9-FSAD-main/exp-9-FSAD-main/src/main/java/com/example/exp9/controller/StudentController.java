package com.example.exp9.controller;

import com.example.exp9.model.Student;
import com.example.exp9.service.StudentService;
import com.example.exp9.exception.InvalidInputException;

import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid ID format. Please enter a number.");
        }

        return service.getStudentById(studentId);
    }
}