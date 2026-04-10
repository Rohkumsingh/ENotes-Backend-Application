package com.enotes.util;

import com.enotes.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
public class FileStorageService {
  private final Path uploadDir;

  public FileStorageService(@Value("${app.upload.dir}") String uploadDir) {
    this.uploadDir = Paths.get(uploadDir).toAbsolutePath().normalize();
    try {
      Files.createDirectories(this.uploadDir);
    } catch (IOException e) {
      throw new BadRequestException("Could not create upload directory");
    }
  }

  public String store(MultipartFile file) {
    try {
      String original = file.getOriginalFilename();
      String ext = original != null && original.contains(".") ? original.substring(original.lastIndexOf('.')) : "";
      String fileName = UUID.randomUUID() + ext;
      Path target = uploadDir.resolve(fileName);
      Files.copy(file.getInputStream(), target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
      return target.toString();
    } catch (IOException e) {
      throw new BadRequestException("File upload failed");
    }
  }

  public Path load(String path) {
    return Paths.get(path).toAbsolutePath().normalize();
  }
}
