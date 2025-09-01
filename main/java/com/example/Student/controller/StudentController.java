package com.example.Student.controller;

import com.example.Student.model.Student;
import com.example.Student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService sr;

    @GetMapping("/get")
    public List<Student> getStudents(){
        return sr.getStudents();
    }

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student stu){
        return sr.addStudent(stu);
    }
}
