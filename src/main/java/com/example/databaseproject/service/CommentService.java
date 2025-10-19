package com.example.databaseproject.service;

import com.example.databaseproject.entity.Comment;
import java.util.List;

public interface CommentService {
    List<Comment> getCommentsByPostId(Long postId);
} 