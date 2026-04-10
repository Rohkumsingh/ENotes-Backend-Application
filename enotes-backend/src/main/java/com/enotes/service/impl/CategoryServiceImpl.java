package com.enotes.service.impl;

import com.enotes.dto.CategoryDto;
import com.enotes.entity.Category;
import com.enotes.entity.User;
import com.enotes.exception.ResourceNotFoundException;
import com.enotes.repository.CategoryRepository;
import com.enotes.service.CategoryService;
import com.enotes.service.UserService;
import com.enotes.util.DtoMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {
  private final CategoryRepository categoryRepository;
  private final UserService userService;

  public CategoryServiceImpl(CategoryRepository categoryRepository, UserService userService) {
    this.categoryRepository = categoryRepository;
    this.userService = userService;
  }

  @Override
  @CacheEvict(value = "categories", key = "#root.target.userService.getCurrentUser().id")
  public CategoryDto create(String name) {
    User user = userService.getCurrentUser();
    Category category = Category.builder().name(name).user(user).build();
    Category saved = categoryRepository.save(category);
    return DtoMapper.toCategoryDto(saved);
  }

  @Override
  @Cacheable(value = "categories", key = "#root.target.userService.getCurrentUser().id")
  public List<CategoryDto> list() {
    User user = userService.getCurrentUser();
    return categoryRepository.findByUser(user)
      .stream()
      .map(DtoMapper::toCategoryDto)
      .collect(Collectors.toList());
  }

  @Override
  @CacheEvict(value = "categories", key = "#root.target.userService.getCurrentUser().id")
  public void delete(Long id) {
    Category category = categoryRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    categoryRepository.delete(category);
  }
}
