package com.example.databaseproject.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Comment {
    private Long id;
    private Long postId;
    private String text;
    private Long userId;
    private LocalDateTime creationDate;
} 