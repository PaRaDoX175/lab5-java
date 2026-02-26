package org.example.lab5.dtos;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

public class UserRegistrationDto {
    @Getter
    @Setter
    private String userName;

    @Getter
    @Setter
    @NotBlank
    @Email
    private String email;

    @Getter
    @Setter
    @NotBlank
    @Size(min = 4, max = 10)
    private String password;

    @Getter
    @Setter
    @Min(20)
    @Max(100)
    private int age;
}
