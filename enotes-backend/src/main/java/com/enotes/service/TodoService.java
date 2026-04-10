package com.enotes.service;

import com.enotes.dto.PageResponse;
import com.enotes.dto.TodoCreateRequest;
import com.enotes.dto.TodoDto;

public interface TodoService {
  TodoDto create(TodoCreateRequest request);
  TodoDto update(Long id, TodoCreateRequest request);
  void delete(Long id);
  TodoDto get(Long id);
  PageResponse<TodoDto> list(int page, int size);
}
