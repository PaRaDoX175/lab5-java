package org.example.lab5.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    private String userName;

    @Getter
    @Setter
    @NotBlank
    @Email
    @Column(unique = true)
    private String email;

    @Getter
    @Setter
    @NotBlank
    private String password;

    @Getter
    @Setter
    @Min(20)
    @Max(100)
    private int age;
}
