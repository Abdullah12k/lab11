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
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "you must add sender id")
    @Column(columnDefinition = "int not null")
    private Integer senderId;

    @NotNull(message = "you must add receiver id")
    @Column(columnDefinition = "int not null")
    private Integer receiverId;

    @NotEmpty(message = "content cant be empty")
    @Size(max = 200, message = "content cant be over 200 letter")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;

    @CreationTimestamp
    private LocalDateTime sentAt;
}
