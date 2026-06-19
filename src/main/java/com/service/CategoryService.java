package com.service;

import com.model.Category;

import java.util.List;

public interface CategoryService {

    List<Category> getAllCategory(Long userId);
    Category createCategory(Category CategoryRequest, Long userId);
    Category updateCategory(Long categoryId, Category category, Long userId);
    void deleteCategory(Long categoryId, Long userId);

}
