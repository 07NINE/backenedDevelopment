package com.example.databaseproject.service;

import com.example.databaseproject.entity.Post;
import java.time.LocalDateTime;
import java.util.List;

public interface PostService {
    List<Post> getAllPosts();
    
    List<Post> searchPostsByTimeRangeAndKeyword(
            LocalDateTime startTime,
            LocalDateTime endTime,
            String keyword
    );

    int getPostsCount(
            LocalDateTime startTime,
            LocalDateTime endTime,
            String keyword
    );
    
    Post getPostById(Long id);
} 