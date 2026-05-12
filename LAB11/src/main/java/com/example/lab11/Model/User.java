package com.example.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "username can not be empty")
    @Size(min = 5, message = "username length should be more than 4 letters")
    @Column(columnDefinition = "varchar(25) not null unique")
    private String username;

    @NotEmpty(message = "password can not be null")
    @Size(min = 8, message = "password must be at least 8 letters")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotEmpty(message = "email can not be empty")
    @Email
    @Column(columnDefinition = "varchar(40) not null unique")
    private String email;

    @CreationTimestamp
    @Column(columnDefinition = "date not null")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationDate;


}
