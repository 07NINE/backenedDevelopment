package com.example.databaseproject.service.impl;

import com.example.databaseproject.entity.Comment;
import com.example.databaseproject.mapper.CommentMapper;
import com.example.databaseproject.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    
    @Autowired
    private CommentMapper commentMapper;
    
    @Override
    public List<Comment> getCommentsByPostId(Long postId) {
        return commentMapper.findCommentsByPostIdOrderByCreationDateDesc(postId);
    }
} 