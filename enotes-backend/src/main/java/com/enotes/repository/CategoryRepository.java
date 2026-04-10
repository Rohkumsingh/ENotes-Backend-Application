package com.enotes.repository;

import com.enotes.entity.Category;
import com.enotes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
  List<Category> findByUser(User user);
}
