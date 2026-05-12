package com.example.Lab11.Repository;

import com.example.Lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {

    Post findPostById(Integer id);

    List<Post> findPostByUserId(Integer id);

    Post findPostByTitle(String title);

    @Query("select p from Post p where p.categoryId = ?1")
    List<Post> givePostBasedCategory(Integer categoryId);

    @Query("select p from Post p where p.publishDate between ?1 AND ?2")
    List<Post> givePostBasedDate(LocalDate fromDate,  LocalDate toDate);

    @Query("select p from Post p where p.publishDate < ?1")
    List<Post> findPostsBeforeDate(LocalDate date);
}
