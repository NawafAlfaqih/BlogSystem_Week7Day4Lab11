package org.example.blogsystem_week7day4lab11.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blogsystem_week7day4lab11.Api.ApiResponse;
import org.example.blogsystem_week7day4lab11.Model.Category;
import org.example.blogsystem_week7day4lab11.Service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCategories() {
        return ResponseEntity.status(200).body(categoryService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(201).body(new ApiResponse("Category added successfully."));
    }

    @PutMapping("/update/id/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id, @RequestBody @Valid Category category, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if (categoryService.updateCategory(id, category)) {
            return ResponseEntity.status(200).body(new ApiResponse("Category updated successfully."));

        }
        return ResponseEntity.status(400).body(new ApiResponse("Category was not found."));
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id) {
        if (categoryService.deleteCategory(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Category deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category was not found."));
    }

    @GetMapping("/get/keyword/{keyword}")
    public ResponseEntity<?> searchCategoriesByUsernameKeyword(@PathVariable String keyword) {
        if (categoryService.searchCategoriesByNameKeyword(keyword).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No Categories found."));
        }
        return ResponseEntity.status(200).body(categoryService.searchCategoriesByNameKeyword(keyword));
    }
}
