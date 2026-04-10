package com.enotes.controller;

import com.enotes.dto.ApiResponse;
import com.enotes.dto.PageResponse;
import com.enotes.dto.TodoCreateRequest;
import com.enotes.dto.TodoDto;
import com.enotes.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
  private final TodoService todoService;

  public TodoController(TodoService todoService) {
    this.todoService = todoService;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<TodoDto>> create(@Valid @RequestBody TodoCreateRequest request) {
    return ResponseEntity.ok(ApiResponse.<TodoDto>builder().success(true).data(todoService.create(request)).build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<TodoDto>> update(@PathVariable Long id, @Valid @RequestBody TodoCreateRequest request) {
    return ResponseEntity.ok(ApiResponse.<TodoDto>builder().success(true).data(todoService.update(id, request)).build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
    todoService.delete(id);
    return ResponseEntity.ok(ApiResponse.<String>builder().success(true).message("Deleted").build());
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<TodoDto>> get(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.<TodoDto>builder().success(true).data(todoService.get(id)).build());
  }

  @GetMapping
  public ResponseEntity<ApiResponse<PageResponse<TodoDto>>> list(@RequestParam(defaultValue = "0") int page,
                                                                @RequestParam(defaultValue = "10") int size) {
    return ResponseEntity.ok(ApiResponse.<PageResponse<TodoDto>>builder().success(true).data(todoService.list(page, size)).build());
  }
}
