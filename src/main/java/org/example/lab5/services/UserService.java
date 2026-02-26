package org.example.lab5.services;

import org.example.lab5.dtos.UserRegistrationDto;
import org.example.lab5.dtos.UserResponseDto;
import org.example.lab5.exceptions.NotFoundException;
import org.example.lab5.mapper.UserMapper;
import org.example.lab5.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    public UserService(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public UserResponseDto userRegistration(UserRegistrationDto dto) {
        var user = mapper.dtoToUser(dto);
        repository.save(user);
        return mapper.userToDto(user);
    }

    public UserResponseDto getUserById(Long id) {
        var user = repository.findById(id).orElseThrow(() -> new NotFoundException("user with id: " + id));

        return mapper.userToDto(user);
    }
}
