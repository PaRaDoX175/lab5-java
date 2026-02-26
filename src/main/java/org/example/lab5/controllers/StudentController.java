package org.example.lab5.controllers;

import jakarta.validation.Valid;
import org.example.lab5.dtos.StudentCreationDto;
import org.example.lab5.dtos.StudentResponseDto;
import org.example.lab5.dtos.StudentUpdateDto;
import org.example.lab5.mapper.StudentMapper;
import org.example.lab5.repositories.StudentRepository;
import org.example.lab5.services.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponseDto addStudent(@Valid @RequestBody StudentCreationDto dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<StudentResponseDto> getStudents() {
        return service.getStudents();
    }

    @PatchMapping("/{id}")
    public StudentResponseDto updateStudent(@PathVariable Long id, @Valid @RequestBody StudentUpdateDto dto) {
        return service.updateStudentPartial(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudentById(id);
    }
}
