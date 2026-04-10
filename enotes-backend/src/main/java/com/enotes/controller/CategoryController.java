package com.enotes.controller;

import com.enotes.dto.ApiResponse;
import com.enotes.dto.CategoryDto;
import com.enotes.service.CategoryService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
  private final CategoryService categoryService;

  public CategoryController(CategoryService categoryService) {
    this.categoryService = categoryService;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CategoryDto>> create(@RequestParam @NotBlank String name) {
    CategoryDto category = categoryService.create(name);
    return ResponseEntity.ok(ApiResponse.<CategoryDto>builder().success(true).data(category).build());
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<CategoryDto>>> list() {
    List<CategoryDto> categories = categoryService.list();
    return ResponseEntity.ok(ApiResponse.<List<CategoryDto>>builder().success(true).data(categories).build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
    categoryService.delete(id);
    return ResponseEntity.ok(ApiResponse.<String>builder().success(true).message("Deleted").build());
  }
}
