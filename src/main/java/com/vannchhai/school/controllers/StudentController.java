package com.vannchhai.school.controllers;

import com.vannchhai.school.model.Student;
import com.vannchhai.school.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(StudentController.ROOT_URL)
public class StudentController {
    public static final String ROOT_URL = "/v2/api/students";
    private StudentService studentService;

    @GetMapping
    public List<Student> getAllStudents() {
        return  studentService.findAll();
    }

}

