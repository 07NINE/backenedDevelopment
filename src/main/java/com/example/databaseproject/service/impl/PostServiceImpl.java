package com.example.databaseproject.service.impl;

import com.example.databaseproject.entity.Post;
import com.example.databaseproject.mapper.PostMapper;
import com.example.databaseproject.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    
    @Autowired
    private PostMapper postMapper;
    
    @Override
    public List<Post> getAllPosts() {
        return postMapper.findAllPosts();
    }
    
    @Override
    public List<Post> searchPostsByTimeRangeAndKeyword(
            LocalDateTime startTime,
            LocalDateTime endTime,
            String keyword
    ) {
        return postMapper.findPostsByTimeRangeAndKeyword(startTime, endTime, keyword);
    }

    @Override
    public int getPostsCount(
            LocalDateTime startTime,
            LocalDateTime endTime,
            String keyword
    ) {
        return postMapper.getPostsCount(startTime, endTime, keyword);
    }
    
    @Override
    public Post getPostById(Long id) {
        return postMapper.findPostById(id);
    }
} 