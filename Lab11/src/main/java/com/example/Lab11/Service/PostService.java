package com.example.Lab11.Service;

import com.example.Lab11.Api.ApiException;
import com.example.Lab11.Model.Post;
import com.example.Lab11.Repository.CategoryRepository;
import com.example.Lab11.Repository.PostRepository;
import com.example.Lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor

public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public void addPost(Post post) {
        if (userRepository.findUserById(post.getUserId()) == null) {
            throw new ApiException("user not found");
        }
        if (categoryRepository.findCategoryById(post.getCategoryId()) == null) {
            throw new ApiException("category not found");
        }
        postRepository.save(post);
    }

    public void updatePost(Integer id, Post post) {
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null) {
            throw new ApiException("Post not found");
        }
        if (userRepository.findUserById(post.getUserId()) == null) {
            throw new ApiException("user not found");
        }
        if (categoryRepository.findCategoryById(post.getCategoryId()) == null) {
            throw new ApiException("category not found");
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setPublishDate(post.getPublishDate());
        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setUserId(post.getUserId());
        postRepository.save(oldPost);
    }

    public void deletePost(Integer id) {
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null) {
            throw new ApiException("Post not found");
        }
        postRepository.delete(oldPost);
    }

    // #1
    public List<Post> findPostByUserId(Integer id) {
        if (userRepository.findUserById(id) == null) {
            throw new ApiException("user not found");
        }
        if (postRepository.findPostByUserId(id).isEmpty()) {
            throw new ApiException("post not found");
        }
        return postRepository.findPostByUserId(id);
    }

    // #2
    public List<Post> findPostByCategoryId(Integer id) {
        if (categoryRepository.findCategoryById(id) == null) {
            throw new ApiException("category not found");
        }
        if (postRepository.givePostBasedCategory(id).isEmpty()) {
            throw new ApiException("post not found");
        }
        return postRepository.givePostBasedCategory(id);
    }

    // #3
    public Post findPostByTitle(String title) {
        if (postRepository.findPostByTitle(title) == null) {
            throw new ApiException("post not found");
        }
        return postRepository.findPostByTitle(title);
    }

    // #4
    public List<Post> givePostBasedDate(LocalDate fromDate, LocalDate toDate) {
        if (postRepository.givePostBasedDate(fromDate, toDate).isEmpty()) {
            throw new ApiException("post not found");
        }
        return postRepository.givePostBasedDate(fromDate, toDate);
    }

    // #5
    public List<Post> getPostsBeforeDate(LocalDate date) {
        List<Post> posts = postRepository.findPostsBeforeDate(date);
        if (posts.isEmpty()) {
            throw new ApiException("No posts found before this date");
        }
        return posts;
    }
}
