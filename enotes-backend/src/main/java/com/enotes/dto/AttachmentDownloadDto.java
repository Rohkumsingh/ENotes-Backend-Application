package com.enotes.dto;

public class AttachmentDownloadDto {
  private String filePath;
  private String originalName;
  private String fileType;

  public AttachmentDownloadDto() {
  }

  public AttachmentDownloadDto(String filePath, String originalName, String fileType) {
    this.filePath = filePath;
    this.originalName = originalName;
    this.fileType = fileType;
  }

  public String getFilePath() { return filePath; }
  public void setFilePath(String filePath) { this.filePath = filePath; }
  public String getOriginalName() { return originalName; }
  public void setOriginalName(String originalName) { this.originalName = originalName; }
  public String getFileType() { return fileType; }
  public void setFileType(String fileType) { this.fileType = fileType; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private String filePath;
    private String originalName;
    private String fileType;

    public Builder filePath(String filePath) { this.filePath = filePath; return this; }
    public Builder originalName(String originalName) { this.originalName = originalName; return this; }
    public Builder fileType(String fileType) { this.fileType = fileType; return this; }
    public AttachmentDownloadDto build() { return new AttachmentDownloadDto(filePath, originalName, fileType); }
  }
}
