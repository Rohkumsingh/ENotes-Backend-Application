package com.enotes.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "attachments")
public class Attachment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String filePath;

  @Column(nullable = false, length = 100)
  private String fileType;

  @Column(nullable = false, length = 200)
  private String originalName;

  @ManyToOne(optional = false)
  @JoinColumn(name = "note_id")
  private Note note;

  public Attachment() {
  }

  public Attachment(Long id, String filePath, String fileType, String originalName, Note note) {
    this.id = id;
    this.filePath = filePath;
    this.fileType = fileType;
    this.originalName = originalName;
    this.note = note;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getFilePath() { return filePath; }
  public void setFilePath(String filePath) { this.filePath = filePath; }
  public String getFileType() { return fileType; }
  public void setFileType(String fileType) { this.fileType = fileType; }
  public String getOriginalName() { return originalName; }
  public void setOriginalName(String originalName) { this.originalName = originalName; }
  public Note getNote() { return note; }
  public void setNote(Note note) { this.note = note; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String filePath;
    private String fileType;
    private String originalName;
    private Note note;

    public Builder id(Long id) { this.id = id; return this; }
    public Builder filePath(String filePath) { this.filePath = filePath; return this; }
    public Builder fileType(String fileType) { this.fileType = fileType; return this; }
    public Builder originalName(String originalName) { this.originalName = originalName; return this; }
    public Builder note(Note note) { this.note = note; return this; }
    public Attachment build() { return new Attachment(id, filePath, fileType, originalName, note); }
  }
}
