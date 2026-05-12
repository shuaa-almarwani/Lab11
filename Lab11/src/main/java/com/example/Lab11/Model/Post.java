package com.example.Lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "title should not be empty")
    @Size(min = 5, message = "title must be more than 4 characters")
    @Column(columnDefinition = "varchar(25) not null unique")
    private String title;
    @NotEmpty(message = "content should not be empty")
    @Column(columnDefinition = "varchar(255) not null")
    @Size(min = 100,message = "content should at least 100 characters")
    private String content;
    @NotNull
    private LocalDate publishDate;


    @NotNull(message = "categoryId should not be null")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    @NotNull(message = "userId should not be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;
}
