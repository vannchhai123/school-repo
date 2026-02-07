package com.vannchhai.school.service.Impls;

import com.vannchhai.school.model.Student;
import com.vannchhai.school.repository.StudentRepository;
import com.vannchhai.school.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }
}
