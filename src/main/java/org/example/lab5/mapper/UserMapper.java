package org.example.lab5.mapper;

import org.example.lab5.dtos.UserRegistrationDto;
import org.example.lab5.dtos.UserResponseDto;
import org.example.lab5.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User dtoToUser(UserRegistrationDto dto) {
        var user = new User();
        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());
        user.setPassword(dto.getPassword());
        return user;
    }

    public UserResponseDto userToDto(User user) {
        var dto = new UserResponseDto();
        dto.setUserName(user.getUserName());
        dto.setEmail(user.getEmail());
        dto.setAge(user.getAge());
        return dto;
    }
}
