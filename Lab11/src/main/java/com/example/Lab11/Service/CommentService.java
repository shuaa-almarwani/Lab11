package com.example.Lab11.Service;

import com.example.Lab11.Api.ApiException;
import com.example.Lab11.Model.Comment;
import com.example.Lab11.Repository.CommentRepository;
import com.example.Lab11.Repository.PostRepository;
import com.example.Lab11.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor

public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;


    public List<Comment> getAllComment() {
        return commentRepository.findAll();
    }

    public void addComment(Comment comment){
        if(userRepository.findUserById(comment.getUserId())==null){
            throw new ApiException("user not found");
        }
        if(postRepository.findPostById(comment.getPostId())==null){
            throw new ApiException("post not found");
        }

        commentRepository.save(comment);
    }

    public void updateComment(Integer id, Comment comment) {
        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null) {
            throw new ApiException("Comment not found");
        }
        if(userRepository.findUserById(comment.getUserId())==null){
            throw new ApiException("user not found");
        }
        if(postRepository.findPostById(comment.getPostId())==null){
            throw new ApiException("post with id not found");
        }
        oldComment.setPostId(comment.getPostId());
        oldComment.setUserId(comment.getUserId());
        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(comment.getCommentDate());
        commentRepository.save(oldComment);
    }


    public void deleteComment(Integer id) {
        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null) {
            throw new ApiException("Comment not found");
        }
        commentRepository.delete(oldComment);
    }

    // #6
    public List<Comment> findCommentByPostId(Integer id) {
        if(postRepository.findPostById(id) == null){
            throw new ApiException("post not found");
        }
        if(commentRepository.findAllByPostId(id).isEmpty()){
            throw new ApiException("comment not found");
        }
        return commentRepository.findAllByPostId(id);
    }

    // #7
    public List<Comment> findCommentByUserId(Integer id) {
        if(userRepository.findUserById(id) == null){
            throw new ApiException("user not found");
        }
        if(commentRepository.findAllByUserId(id).isEmpty()){
            throw new ApiException("comment not found");
        }
        return commentRepository.findAllByUserId(id);
    }

}
