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
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "user id can not be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;
    @NotNull(message = "post id can not be null")
    @Column(columnDefinition = "int not null")
    private Integer postId;

    @NotEmpty(message = "content cant be empty")
    @Size(max = 200, message = "content cant be over 200")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;

    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime commentDate;

}
