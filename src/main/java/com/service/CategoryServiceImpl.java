package com.service;

import com.model.Category;
import com.model.User;
import com.repository.CategoryRepository;
import com.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl  implements  CategoryService{
    private  final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(UserRepository userRepository, CategoryRepository categoryRepository) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }


    @Override
    public List<Category> getAllCategory(Long userId) {
        List<Category> data = categoryRepository.findByUserId(userId);
        return data;
    }

    @Override
    public Category createCategory(Category categoryRequest, Long userId) {
     User user = userRepository.findById(userId)
             .orElseThrow(()-> new RuntimeException("User not found"));
     Optional<Category> existing = categoryRepository.findByNameAndUserId(categoryRequest.getName(),userId);
     if (existing.isPresent()){
         throw new RuntimeException("Category already exists");
     }

     categoryRequest.setUser(user);
      return categoryRepository.save(categoryRequest);
    }

    private Category convertToEntity(Category category) {
        Category data = new Category();
        data.setName(category.getName());
        data.setColor(category.getColor());
        data.setUser(category.getUser());

        return data;
    }




    @Override
    public Category updateCategory(Long categoryId, Category category, Long userId) {
        Category existingCategory = categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));
        if (!existingCategory.getUser().getId().equals(userId)){
            throw  new RuntimeException("Unauthorized");
        }
        existingCategory.setName(category.getName());
        existingCategory.setColor(category.getColor());
        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(Long categoryId, Long userId) {
        Category existingCategory = categoryRepository.findById(categoryId).orElseThrow(()-> new RuntimeException("Category not found"));
        if (!existingCategory.getUser().getId().equals(userId)){
            throw  new RuntimeException("Unauthorized");
        }
          categoryRepository.deleteById(categoryId);

    }
}
