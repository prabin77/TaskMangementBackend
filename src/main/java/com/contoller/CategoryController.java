package com.contoller;

import com.model.Category;
import com.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:4200")
public class CategoryController {
    private final CategoryService categoryService;


    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<Category>> getCategory(@RequestParam Long userId){
       List<Category> categories= categoryService.getAllCategory(userId);
        return ResponseEntity.ok().body(categories);
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category,@RequestParam Long userId ){
        Category data=categoryService.createCategory(category,userId);
        return new ResponseEntity<>(data, HttpStatus.CREATED);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long categoryId,@RequestBody   Category category,@RequestParam Long userId){
        Category data = categoryService.updateCategory(categoryId,category,userId);
        return  new ResponseEntity<>(data,HttpStatus.OK);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId,@RequestParam Long userId){
        categoryService.deleteCategory(categoryId,userId);
        return ResponseEntity.status(HttpStatus.OK).body("Category Deleted Successfully");
    }
}
