package com.enotes.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "todos")
public class Todo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 200)
  private String title;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private TodoStatus status;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private TodoPriority priority;

  private Instant reminderTime;

  @Column(nullable = false)
  private boolean reminderSent;

  @ManyToOne(optional = false)
  @JoinColumn(name = "user_id")
  private User user;

  public Todo() {
  }

  public Todo(Long id, String title, String description, TodoStatus status, TodoPriority priority,
              Instant reminderTime, boolean reminderSent, User user) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.status = status;
    this.priority = priority;
    this.reminderTime = reminderTime;
    this.reminderSent = reminderSent;
    this.user = user;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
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
  public boolean isReminderSent() { return reminderSent; }
  public void setReminderSent(boolean reminderSent) { this.reminderSent = reminderSent; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String title;
    private String description;
    private TodoStatus status;
    private TodoPriority priority;
    private Instant reminderTime;
    private boolean reminderSent;
    private User user;

    public Builder id(Long id) { this.id = id; return this; }
    public Builder title(String title) { this.title = title; return this; }
    public Builder description(String description) { this.description = description; return this; }
    public Builder status(TodoStatus status) { this.status = status; return this; }
    public Builder priority(TodoPriority priority) { this.priority = priority; return this; }
    public Builder reminderTime(Instant reminderTime) { this.reminderTime = reminderTime; return this; }
    public Builder reminderSent(boolean reminderSent) { this.reminderSent = reminderSent; return this; }
    public Builder user(User user) { this.user = user; return this; }

    public Todo build() {
      return new Todo(id, title, description, status, priority, reminderTime, reminderSent, user);
    }
  }
}
