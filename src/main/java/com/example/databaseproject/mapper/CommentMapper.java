package com.example.databaseproject.mapper;

import com.example.databaseproject.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface CommentMapper {
    @Select("SELECT * FROM comments WHERE post_id = #{postId} ORDER BY creation_date DESC")
    List<Comment> findCommentsByPostIdOrderByCreationDateDesc(@Param("postId") Long postId);
} 