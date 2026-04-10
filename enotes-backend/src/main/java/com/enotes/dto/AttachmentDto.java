package com.enotes.dto;

public class AttachmentDto {
  private Long id;
  private String originalName;
  private String fileType;
  private String downloadUrl;

  public AttachmentDto() {
  }

  public AttachmentDto(Long id, String originalName, String fileType, String downloadUrl) {
    this.id = id;
    this.originalName = originalName;
    this.fileType = fileType;
    this.downloadUrl = downloadUrl;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getOriginalName() { return originalName; }
  public void setOriginalName(String originalName) { this.originalName = originalName; }
  public String getFileType() { return fileType; }
  public void setFileType(String fileType) { this.fileType = fileType; }
  public String getDownloadUrl() { return downloadUrl; }
  public void setDownloadUrl(String downloadUrl) { this.downloadUrl = downloadUrl; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String originalName;
    private String fileType;
    private String downloadUrl;

    public Builder id(Long id) { this.id = id; return this; }
    public Builder originalName(String originalName) { this.originalName = originalName; return this; }
    public Builder fileType(String fileType) { this.fileType = fileType; return this; }
    public Builder downloadUrl(String downloadUrl) { this.downloadUrl = downloadUrl; return this; }
    public AttachmentDto build() { return new AttachmentDto(id, originalName, fileType, downloadUrl); }
  }
}
