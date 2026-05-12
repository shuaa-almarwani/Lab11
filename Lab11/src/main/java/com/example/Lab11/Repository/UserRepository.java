package com.example.Lab11.Repository;

import com.example.Lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserById(Integer id);
    @Query("select u from User u where u.username = ?1 and u.password = ?2")
    User findUserByUsernameAndPassword(String username, String password);
}
