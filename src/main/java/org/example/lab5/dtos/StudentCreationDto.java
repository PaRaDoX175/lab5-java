package org.example.lab5.dtos;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.example.lab5.entities.Student;

public class StudentCreationDto {
    public StudentCreationDto(String firstName, String lastName, String email, Integer age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    @Getter
    @Setter
    @NotBlank
    @Size(max = 250)
    private String firstName;

    @Getter
    @Setter
    @NotBlank
    @Size(max = 250)
    private String lastName;

    @Getter
    @Setter
    @NotBlank
    @Email
    private String email;

    @Getter
    @Setter
    @NotNull
    @Min(18)
    @Max(100)
    private int age;

}
