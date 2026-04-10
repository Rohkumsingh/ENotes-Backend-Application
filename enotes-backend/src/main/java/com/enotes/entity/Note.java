package com.enotes.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "notes")
public class Note {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 200)
  private String title;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String content;

  @ManyToOne
  @JoinColumn(name = "category_id")
  private Category category;

  @Column(nullable = false)
  private boolean favorite;

  @ManyToOne(optional = false)
  @JoinColumn(name = "user_id")
  private User user;

  @OneToMany(mappedBy = "note", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Attachment> attachments = new ArrayList<>();

  @Column(nullable = false)
  private Instant createdAt;

  @Column(nullable = false)
  private Instant updatedAt;

  public Note() {
  }

  public Note(Long id, String title, String content, Category category, boolean favorite, User user,
              List<Attachment> attachments, Instant createdAt, Instant updatedAt) {
    this.id = id;
    this.title = title;
    this.content = content;
    this.category = category;
    this.favorite = favorite;
    this.user = user;
    this.attachments = attachments != null ? attachments : new ArrayList<>();
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public Category getCategory() { return category; }
  public void setCategory(Category category) { this.category = category; }
  public boolean isFavorite() { return favorite; }
  public void setFavorite(boolean favorite) { this.favorite = favorite; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public List<Attachment> getAttachments() { return attachments; }
  public void setAttachments(List<Attachment> attachments) { this.attachments = attachments; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
  public Instant getUpdatedAt() { return updatedAt; }
  public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String title;
    private String content;
    private Category category;
    private boolean favorite;
    private User user;
    private List<Attachment> attachments = new ArrayList<>();
    private Instant createdAt;
    private Instant updatedAt;

    public Builder id(Long id) { this.id = id; return this; }
    public Builder title(String title) { this.title = title; return this; }
    public Builder content(String content) { this.content = content; return this; }
    public Builder category(Category category) { this.category = category; return this; }
    public Builder favorite(boolean favorite) { this.favorite = favorite; return this; }
    public Builder user(User user) { this.user = user; return this; }
    public Builder attachments(List<Attachment> attachments) { this.attachments = attachments; return this; }
    public Builder createdAt(Instant createdAt) { this.createdAt = createdAt; return this; }
    public Builder updatedAt(Instant updatedAt) { this.updatedAt = updatedAt; return this; }

    public Note build() {
      return new Note(id, title, content, category, favorite, user, attachments, createdAt, updatedAt);
    }
  }
}
