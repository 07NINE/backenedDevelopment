package com.example.databaseproject.controller;

import com.example.databaseproject.entity.Post;
import com.example.databaseproject.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    
    @Autowired
    private PostService postService;
    
    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }
    
    @GetMapping("/search")
    public List<Post> searchPosts(
            @RequestParam(value = "startTime", required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm") LocalDateTime startTime,

            @RequestParam(value = "endTime", required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm") LocalDateTime endTime,

            @RequestParam(value = "keyword", required = false) String keyword
    ) {
        List<Post> list = postService.searchPostsByTimeRangeAndKeyword(startTime, endTime, keyword);
        for(Post post: list){
            System.out.println("&&&"+post.getCreationDate()+post.getTitle()+post.getBody());
        }
        return postService.searchPostsByTimeRangeAndKeyword(startTime, endTime, keyword);
    }

    @GetMapping("/count")
    public int getPostCount(
            @RequestParam(value = "startTime", required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm") LocalDateTime startTime,

            @RequestParam(value = "endTime", required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm") LocalDateTime endTime,

            @RequestParam(value = "keyword", required = false) String keyword
    ) {
        return postService.getPostsCount(startTime, endTime, keyword);
    }
    
    @GetMapping("/{id}")
    public Post getPostById(@PathVariable Long id) {
        return postService.getPostById(id);
    }
} 