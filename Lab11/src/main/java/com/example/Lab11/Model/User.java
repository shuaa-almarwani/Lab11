package com.example.Lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "username should not be empty")
    @Size(min = 5, message = "username have to be more than 4 characters")
    @Column(columnDefinition = "varchar(25) not null")
    private String username;

    @NotEmpty(message = "password should not be empty")
    @Size(min = 5, message = "password have to be more than 4 characters")
    @Column(columnDefinition = "varchar(15) not null")
    private String password;
    @Email(message = "email must be valid email")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;
    @NotNull
    private LocalDate registrationDate;


}