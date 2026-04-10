package com.enotes.service;

import com.enotes.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
  CategoryDto create(String name);
  List<CategoryDto> list();
  void delete(Long id);
}
