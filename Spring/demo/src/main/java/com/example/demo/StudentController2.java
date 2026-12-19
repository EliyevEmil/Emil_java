package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController2 {

    private List<Student3> students = new ArrayList<>();

    @PostMapping("/students")
    public Student3 addStudent(@RequestBody Student3 student) {
        students.add(student);
        return student;
    }

    @GetMapping("/students")
    public List<Student3> getStudents() {
        return students;
    }
}