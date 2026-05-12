package com.example.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "category id can not be null")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;
    @NotNull(message = "user id can not be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;
    // when someone post the time will be the exact time got post
    @CreationTimestamp
    private LocalDateTime publishDate;
    @NotEmpty(message = "content cant be empty")
    @Size(max = 25, message = "title must not exceed 25 letters")
    @Column(columnDefinition = "varchar(25) not null")
    private String title;
    @NotEmpty(message = "content cant be empty")
    @Size(max = 200, message = "content must not exceed 200 letters")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;

}
