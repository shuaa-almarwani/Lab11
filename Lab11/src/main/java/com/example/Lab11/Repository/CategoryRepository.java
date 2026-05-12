package com.example.Lab11.Repository;

import com.example.Lab11.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Integer> {

    Category findCategoryById(Integer id);

}
