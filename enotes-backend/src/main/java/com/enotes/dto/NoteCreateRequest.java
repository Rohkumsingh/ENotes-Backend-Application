package com.enotes.dto;

import jakarta.validation.constraints.NotBlank;

public class NoteCreateRequest {
  @NotBlank
  private String title;

  @NotBlank
  private String content;

  private Long categoryId;
  private boolean favorite;

  public NoteCreateRequest() {
  }

  public NoteCreateRequest(String title, String content, Long categoryId, boolean favorite) {
    this.title = title;
    this.content = content;
    this.categoryId = categoryId;
    this.favorite = favorite;
  }

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public Long getCategoryId() { return categoryId; }
  public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
  public boolean isFavorite() { return favorite; }
  public void setFavorite(boolean favorite) { this.favorite = favorite; }
}
