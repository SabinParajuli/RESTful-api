package com.example.rest.controller;

import com.example.rest.model.Student;
import com.example.rest.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.loadStudents();
    }

    @PostMapping("/students")
    public List<Student> updateStudents() {
        return studentService.loadStudents();
    }


    



}
