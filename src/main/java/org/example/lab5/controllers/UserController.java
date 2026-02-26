package org.example.lab5.controllers;

import jakarta.validation.Valid;
import org.example.lab5.dtos.UserRegistrationDto;
import org.example.lab5.dtos.UserResponseDto;
import org.example.lab5.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto addUser(@Valid @RequestBody UserRegistrationDto dto) {
        return service.userRegistration(dto);
    }

    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }
}
