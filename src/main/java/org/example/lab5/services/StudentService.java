package org.example.lab5.services;

import org.example.lab5.dtos.StudentCreationDto;
import org.example.lab5.dtos.StudentResponseDto;
import org.example.lab5.dtos.StudentUpdateDto;
import org.example.lab5.exceptions.DuplicateEmailException;
import org.example.lab5.exceptions.NotFoundException;
import org.example.lab5.mapper.StudentMapper;
import org.example.lab5.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final StudentMapper mapper;

    public StudentService(StudentRepository repository, StudentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public StudentResponseDto create(StudentCreationDto dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException(dto.getEmail());
        }

        var student = mapper.dtoToStudent(dto);
        repository.save(student);
        return mapper.studentToDto(student);
    }

    public StudentResponseDto getStudentById(Long id) {
        var student = repository.findById(id).orElseThrow(() -> new NotFoundException(String.valueOf(id)));
        return mapper.studentToDto(student);
    }

    public List<StudentResponseDto> getStudents() {
        List<StudentResponseDto> dtos = new ArrayList<>();

        for (var s : repository.findAll()) {
            var dto = mapper.studentToDto(s);
            dtos.add(dto);
        }

        return dtos;
    }

    public StudentResponseDto updateStudentPartial(Long id, StudentUpdateDto dto) {
        var student = repository.findById(id).orElseThrow(() -> new NotFoundException(String.valueOf(id)));

        if (dto.getEmail() != null && !dto.getEmail().equalsIgnoreCase(student.getEmail())) {
            student.setEmail(dto.getEmail());
        }

        mapper.partialUpdate(dto, student);
        repository.save(student);
        return mapper.studentToDto(student);
    }

    public void deleteStudentById(Long id) {
        repository.deleteById(id);
    }
}
