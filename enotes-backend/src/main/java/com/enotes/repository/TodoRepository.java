package com.enotes.repository;

import com.enotes.entity.Todo;
import com.enotes.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
  Page<Todo> findByUser(User user, Pageable pageable);
  List<Todo> findByReminderTimeBeforeAndReminderSentFalse(Instant now);
}
