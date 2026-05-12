package com.example.Lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "content should not be empty")
    @Column(columnDefinition = "varchar(255) not null")
    private String content;

    @NotNull
    private LocalDate commentDate;


    @NotNull(message = "postId should not be null")
    @Column(columnDefinition = "int not null")
    private Integer postId;
    @NotNull(message = "userId should not be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;
}
