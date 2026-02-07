package com.vannchhai.school.service;

import com.vannchhai.school.model.Student;
import com.vannchhai.school.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public interface StudentService {

    List<Student> findAll();
}
