package com.vannchhai.school.mapper;

import com.vannchhai.school.dto.AddStudentRequest;
import com.vannchhai.school.dto.students.StudentResponse;
import com.vannchhai.school.model.Student;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentMapper {

    StudentResponse toStudentResponse(Student student);

    Student toStudentRequest(AddStudentRequest addStudentRequest);
}
