package com.enotes.dto;

import com.enotes.entity.TodoPriority;
import com.enotes.entity.TodoStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public class TodoCreateRequest {
  @NotBlank
  private String title;

  private String description;
  private TodoStatus status;
  private TodoPriority priority;
  private Instant reminderTime;

  public TodoCreateRequest() {
  }

  public TodoCreateRequest(String title, String description, TodoStatus status, TodoPriority priority, Instant reminderTime) {
    this.title = title;
    this.description = description;
    this.status = status;
    this.priority = priority;
    this.reminderTime = reminderTime;
  }

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public TodoStatus getStatus() { return status; }
  public void setStatus(TodoStatus status) { this.status = status; }
  public TodoPriority getPriority() { return priority; }
  public void setPriority(TodoPriority priority) { this.priority = priority; }
  public Instant getReminderTime() { return reminderTime; }
  public void setReminderTime(Instant reminderTime) { this.reminderTime = reminderTime; }
}
