package org.example.lab5.dtos;

import lombok.Getter;
import lombok.Setter;

public class UserResponseDto {
    @Getter
    @Setter
    private String userName;

    @Getter
    @Setter
    private String email;

    @Getter
    @Setter
    private int age;
}
