package com.example.Lab11.Service;

import com.example.Lab11.Api.ApiException;
import com.example.Lab11.Model.Category;
import com.example.Lab11.Repository.CategoryRepository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public List<Category> getAllCategory() {
        return categoryRepository.findAll();
    }


    public void addCategory(Category category){
        categoryRepository.save(category);
    }


    public void updateCategory(Integer id, Category category) {
        Category oldCategory= categoryRepository.findCategoryById(id);
        if (oldCategory == null) {
            throw new ApiException("category not found");
        }

       oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
    }


    public void deleteCategory(Integer id) {
        Category oldCategory = categoryRepository.findCategoryById(id);
        if (oldCategory == null) {
            throw new ApiException("Category not found");
        }
        categoryRepository.delete(oldCategory);
    }

}
