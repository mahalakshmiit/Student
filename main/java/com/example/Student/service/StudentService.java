package com.example.Student.service;

import com.example.Student.model.Student;
import com.example.Student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository sr;

    public List<Student> getStudents() {
        return sr.findAll();
    }

    public Student addStudent(Student stu) {
        return sr.save(stu);
    }
}
