package com.example.databaseproject.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Post {
    private Long id;
    private String postType;
    private Integer score;
    private String body;
    private String title;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", shape = JsonFormat.Shape.STRING)
    private LocalDateTime creationDate;
    private Long userId;
} 