package com.enotes.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 100)
  private String name;

  @ManyToOne(optional = false)
  @JoinColumn(name = "user_id")
  private User user;

  public Category() {
  }

  public Category(Long id, String name, User user) {
    this.id = id;
    this.name = name;
    this.user = user;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String name;
    private User user;

    public Builder id(Long id) { this.id = id; return this; }
    public Builder name(String name) { this.name = name; return this; }
    public Builder user(User user) { this.user = user; return this; }
    public Category build() { return new Category(id, name, user); }
  }
}
