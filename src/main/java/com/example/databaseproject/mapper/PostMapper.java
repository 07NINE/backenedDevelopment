package com.example.databaseproject.mapper;

import com.example.databaseproject.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface PostMapper {
    @Select("SELECT * FROM posts")
    List<Post> findAllPosts();

    @Select("<script>" +
            "SELECT * FROM posts " +
            "WHERE 1=1 " +
            "<if test='startTime != null'>" +
            "AND creationDate &gt;= #{startTime} " +
            "</if>" +
            "<if test='endTime != null'>" +
            "AND creationDate &lt;= #{endTime} " +
            "</if>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{keyword}, '%') OR body LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY creationDate ASC " +
            "LIMIT 20" +
            "</script>")
    List<Post> findPostsByTimeRangeAndKeyword(
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("keyword") String keyword
    );

    @Select("<script>" +
            "SELECT COUNT(*) FROM posts " +
            "WHERE 1=1 " +
            "<if test='startTime != null'>" +
            "AND creationDate &gt;= #{startTime} " +
            "</if>" +
            "<if test='endTime != null'>" +
            "AND creationDate &lt;= #{endTime} " +
            "</if>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{keyword}, '%') OR body LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "</script>")
    int getPostsCount(
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("keyword") String keyword
    );

    @Select("SELECT * FROM posts WHERE id = #{id}")
    Post findPostById(@Param("id") Long id);
}