package com.example.Lab11.Repository;

import com.example.Lab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
        Comment findCommentById(Integer id);
        List<Comment> findAllByPostId(Integer id);
        List<Comment> findAllByUserId(Integer id);
}
