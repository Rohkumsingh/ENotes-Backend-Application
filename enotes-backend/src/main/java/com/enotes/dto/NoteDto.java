package com.enotes.dto;

import java.time.Instant;
import java.util.List;

public class NoteDto {
  private Long id;
  private String title;
  private String content;
  private boolean favorite;
  private CategoryDto category;
  private List<AttachmentDto> attachments;
  private Instant createdAt;
  private Instant updatedAt;

  public NoteDto() {
  }

  public NoteDto(Long id, String title, String content, boolean favorite, CategoryDto category,
                 List<AttachmentDto> attachments, Instant createdAt, Instant updatedAt) {
    this.id = id;
    this.title = title;
    this.content = content;
    this.favorite = favorite;
    this.category = category;
    this.attachments = attachments;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public boolean isFavorite() { return favorite; }
  public void setFavorite(boolean favorite) { this.favorite = favorite; }
  public CategoryDto getCategory() { return category; }
  public void setCategory(CategoryDto category) { this.category = category; }
  public List<AttachmentDto> getAttachments() { return attachments; }
  public void setAttachments(List<AttachmentDto> attachments) { this.attachments = attachments; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
  public Instant getUpdatedAt() { return updatedAt; }
  public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String title;
    private String content;
    private boolean favorite;
    private CategoryDto category;
    private List<AttachmentDto> attachments;
    private Instant createdAt;
    private Instant updatedAt;

    public Builder id(Long id) { this.id = id; return this; }
    public Builder title(String title) { this.title = title; return this; }
    public Builder content(String content) { this.content = content; return this; }
    public Builder favorite(boolean favorite) { this.favorite = favorite; return this; }
    public Builder category(CategoryDto category) { this.category = category; return this; }
    public Builder attachments(List<AttachmentDto> attachments) { this.attachments = attachments; return this; }
    public Builder createdAt(Instant createdAt) { this.createdAt = createdAt; return this; }
    public Builder updatedAt(Instant updatedAt) { this.updatedAt = updatedAt; return this; }

    public NoteDto build() {
      return new NoteDto(id, title, content, favorite, category, attachments, createdAt, updatedAt);
    }
  }
}
