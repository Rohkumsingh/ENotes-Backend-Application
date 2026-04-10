package com.enotes.repository;

import com.enotes.entity.Note;
import com.enotes.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
  Page<Note> findByUser(User user, Pageable pageable);
  Page<Note> findByUserAndFavoriteTrue(User user, Pageable pageable);
  List<Note> findAllByUser(User user);

  @Query("SELECT n FROM Note n WHERE n.user = :user AND (LOWER(n.title) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(n.content) LIKE LOWER(CONCAT('%', :q, '%')) OR (n.category IS NOT NULL AND LOWER(n.category.name) LIKE LOWER(CONCAT('%', :q, '%'))))")
  Page<Note> search(@Param("user") User user, @Param("q") String q, Pageable pageable);
}
