package com.ishu.finsight.service;

import com.ishu.finsight.dto.CategoryRequest;
import com.ishu.finsight.entity.Category;
import com.ishu.finsight.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Add Category
    public Category addCategory(CategoryRequest request) {

        Category category = new Category();
        category.setCategoryName(request.getCategoryName());

        return categoryRepository.save(category);
    }

    // Get All Categories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}