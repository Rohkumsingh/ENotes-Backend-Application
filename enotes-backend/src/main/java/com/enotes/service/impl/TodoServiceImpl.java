package com.enotes.service.impl;

import com.enotes.dto.PageResponse;
import com.enotes.dto.TodoCreateRequest;
import com.enotes.dto.TodoDto;
import com.enotes.entity.Todo;
import com.enotes.entity.TodoPriority;
import com.enotes.entity.TodoStatus;
import com.enotes.entity.User;
import com.enotes.exception.ResourceNotFoundException;
import com.enotes.repository.TodoRepository;
import com.enotes.service.TodoService;
import com.enotes.service.UserService;
import com.enotes.util.DtoMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoServiceImpl implements TodoService {
  private final TodoRepository todoRepository;
  private final UserService userService;

  public TodoServiceImpl(TodoRepository todoRepository, UserService userService) {
    this.todoRepository = todoRepository;
    this.userService = userService;
  }

  @Override
  public TodoDto create(TodoCreateRequest request) {
    User user = userService.getCurrentUser();
    Todo todo = Todo.builder()
      .title(request.getTitle())
      .description(request.getDescription())
      .status(request.getStatus() != null ? request.getStatus() : TodoStatus.TODO)
      .priority(request.getPriority() != null ? request.getPriority() : TodoPriority.MEDIUM)
      .reminderTime(request.getReminderTime())
      .reminderSent(false)
      .user(user)
      .build();
    return DtoMapper.toTodoDto(todoRepository.save(todo));
  }

  @Override
  public TodoDto update(Long id, TodoCreateRequest request) {
    Todo todo = getTodoOwned(id);
    todo.setTitle(request.getTitle());
    todo.setDescription(request.getDescription());
    if (request.getStatus() != null) {
      todo.setStatus(request.getStatus());
    }
    if (request.getPriority() != null) {
      todo.setPriority(request.getPriority());
    }
    todo.setReminderTime(request.getReminderTime());
    return DtoMapper.toTodoDto(todoRepository.save(todo));
  }

  @Override
  public void delete(Long id) {
    Todo todo = getTodoOwned(id);
    todoRepository.delete(todo);
  }

  @Override
  public TodoDto get(Long id) {
    return DtoMapper.toTodoDto(getTodoOwned(id));
  }

  @Override
  public PageResponse<TodoDto> list(int page, int size) {
    User user = userService.getCurrentUser();
    Page<Todo> todos = todoRepository.findByUser(user, PageRequest.of(page, size, Sort.by("id").descending()));
    List<TodoDto> content = todos.getContent().stream().map(DtoMapper::toTodoDto).collect(Collectors.toList());
    return PageResponse.<TodoDto>builder()
      .content(content)
      .page(todos.getNumber())
      .size(todos.getSize())
      .totalElements(todos.getTotalElements())
      .totalPages(todos.getTotalPages())
      .build();
  }

  private Todo getTodoOwned(Long id) {
    User user = userService.getCurrentUser();
    Todo todo = todoRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));
    if (!todo.getUser().getId().equals(user.getId())) {
      throw new ResourceNotFoundException("Todo not found");
    }
    return todo;
  }
}
