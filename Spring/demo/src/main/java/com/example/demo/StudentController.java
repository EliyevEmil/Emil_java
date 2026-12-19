package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/studentinfo")
    public Student2 getStudentInfo() {
        Student2 student = new Student2("James", "Brown", 6);
        return student;
    }
}