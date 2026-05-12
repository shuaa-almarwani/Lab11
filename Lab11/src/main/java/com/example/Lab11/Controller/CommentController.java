package com.example.Lab11.Controller;

import com.example.Lab11.Api.ApiResponse;
import com.example.Lab11.Model.Comment;
import com.example.Lab11.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllComment() {
        return ResponseEntity.status(200).body(commentService.getAllComment());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        commentService.addComment(comment);
        return ResponseEntity.status(201).body(new ApiResponse("comment added successfully"));

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment (@PathVariable Integer id , @RequestBody @Valid Comment comment, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        commentService.updateComment(id,comment);
        return ResponseEntity.status(200).body(new ApiResponse("comment updated successfully"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id) {
        commentService.deleteComment(id);
        return ResponseEntity.status(200).body(new ApiResponse(" Comment deleted successfully "));
    }

    @GetMapping("get-comment-by-post-id/{id}")
    public ResponseEntity<?> getCommentByPostId(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(commentService.findCommentByPostId(id));
    }

    @GetMapping("comment-by-user-id/{id}")
    public ResponseEntity<?> getCommentByUserId(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(commentService.findCommentByUserId(id));
    }



}
