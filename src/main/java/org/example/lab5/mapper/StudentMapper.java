package org.example.lab5.mapper;

import org.example.lab5.dtos.StudentCreationDto;
import org.example.lab5.dtos.StudentResponseDto;
import org.example.lab5.dtos.StudentUpdateDto;
import org.example.lab5.entities.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public StudentResponseDto studentToDto(Student student) {
        return new StudentResponseDto(student.getFirstName(), student.getLastName(), student.getEmail(), student.getAge());
    }

    public Student dtoToStudent(StudentCreationDto dto) {
        return new Student(dto.getFirstName(), dto.getLastName(), dto.getEmail(), dto.getAge());
    }

    public void partialUpdate(StudentUpdateDto dto, Student s) {
        if (dto.getFirstName() != null) s.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) s.setLastName(dto.getLastName());
        if (dto.getAge() != null) s.setAge(dto.getAge());
        if (dto.getEmail() != null) s.setEmail(dto.getEmail());
    }
}
