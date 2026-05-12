package com.example.Lab11.Controller;

import com.example.Lab11.Api.ApiResponse;
import com.example.Lab11.Model.Post;
import com.example.Lab11.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor

public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPosts() {
        return ResponseEntity.status(200).body(postService.getAllPosts());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        postService.addPost(post);
        return ResponseEntity.status(201).body(new ApiResponse("Post added successfully "));

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id, @RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        postService.updatePost(id, post);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id) {
        postService.deletePost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully "));

    }

    @GetMapping("get-all-post/{id}")
    public ResponseEntity<?> getAllPostByUserId(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(postService.findPostByUserId(id));
    }

    @GetMapping("get-post-by-category-id/{id}")
    public ResponseEntity<?> getPostByCategoryId(@PathVariable Integer id) {
return ResponseEntity.status(200).body(postService.findPostByCategoryId(id));
    }
    @GetMapping("get-post-by-title/{title}")
    public ResponseEntity<?> getPostByTitle( @PathVariable String title) {
        return ResponseEntity.status(200).body(postService.findPostByTitle(title));
    }

    @GetMapping("get-post-based-date/{fromDate}/{toDate}")
    public ResponseEntity<?> getPostBasedDate(@PathVariable LocalDate fromDate, @PathVariable LocalDate toDate) {
        return ResponseEntity.status(200).body(postService.givePostBasedDate(fromDate, toDate));
    }
    @GetMapping("/get-before/{date}")
    public ResponseEntity<?> getPostsBeforeDate(@PathVariable LocalDate date) {
        return ResponseEntity.status(200).body(postService.getPostsBeforeDate(date));
    }
}
