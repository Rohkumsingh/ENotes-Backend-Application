package com.enotes.controller;

import com.enotes.dto.ApiResponse;
import com.enotes.dto.AttachmentDownloadDto;
import com.enotes.dto.NoteCreateRequest;
import com.enotes.dto.NoteDto;
import com.enotes.dto.PageResponse;
import com.enotes.service.NoteService;
import com.enotes.util.FileStorageService;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {
  private final NoteService noteService;
  private final FileStorageService fileStorageService;

  public NoteController(NoteService noteService, FileStorageService fileStorageService) {
    this.noteService = noteService;
    this.fileStorageService = fileStorageService;
  }

  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<ApiResponse<NoteDto>> create(
    @RequestPart("note") @Valid NoteCreateRequest request,
    @RequestPart(value = "files", required = false) List<MultipartFile> files) {

    NoteDto note = noteService.create(request, files);
    return ResponseEntity.ok(ApiResponse.<NoteDto>builder().success(true).data(note).build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<NoteDto>> update(@PathVariable Long id, @Valid @RequestBody NoteCreateRequest request) {
    NoteDto note = noteService.update(id, request);
    return ResponseEntity.ok(ApiResponse.<NoteDto>builder().success(true).data(note).build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
    noteService.delete(id);
    return ResponseEntity.ok(ApiResponse.<String>builder().success(true).message("Deleted").build());
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<NoteDto>> get(@PathVariable Long id) {
    NoteDto note = noteService.get(id);
    return ResponseEntity.ok(ApiResponse.<NoteDto>builder().success(true).data(note).build());
  }

  @GetMapping
  public ResponseEntity<ApiResponse<PageResponse<NoteDto>>> list(@RequestParam(defaultValue = "0") int page,
                                                                @RequestParam(defaultValue = "10") int size) {
    return ResponseEntity.ok(ApiResponse.<PageResponse<NoteDto>>builder().success(true).data(noteService.list(page, size)).build());
  }

  @GetMapping("/search")
  public ResponseEntity<ApiResponse<PageResponse<NoteDto>>> search(@RequestParam String q,
                                                                   @RequestParam(defaultValue = "0") int page,
                                                                   @RequestParam(defaultValue = "10") int size) {
    return ResponseEntity.ok(ApiResponse.<PageResponse<NoteDto>>builder().success(true).data(noteService.search(q, page, size)).build());
  }

  @GetMapping("/favorites")
  public ResponseEntity<ApiResponse<PageResponse<NoteDto>>> favorites(@RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size) {
    return ResponseEntity.ok(ApiResponse.<PageResponse<NoteDto>>builder().success(true).data(noteService.favorites(page, size)).build());
  }

  @PostMapping("/{id}/favorite")
  public ResponseEntity<ApiResponse<NoteDto>> toggleFavorite(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.<NoteDto>builder().success(true).data(noteService.toggleFavorite(id)).build());
  }

  @PostMapping("/{id}/copy")
  public ResponseEntity<ApiResponse<NoteDto>> copy(@PathVariable Long id) {
    return ResponseEntity.ok(ApiResponse.<NoteDto>builder().success(true).data(noteService.copy(id)).build());
  }

  @GetMapping("/{id}/export/pdf")
  public ResponseEntity<byte[]> exportSinglePdf(@PathVariable Long id) {
    byte[] bytes = noteService.exportSinglePdf(id);
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=note.pdf")
      .contentType(MediaType.APPLICATION_PDF)
      .body(bytes);
  }

  @GetMapping("/{id}/export/excel")
  public ResponseEntity<byte[]> exportSingleExcel(@PathVariable Long id) {
    byte[] bytes = noteService.exportSingleExcel(id);
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=note.xlsx")
      .contentType(MediaType.APPLICATION_OCTET_STREAM)
      .body(bytes);
  }

  @GetMapping("/export/pdf")
  public ResponseEntity<byte[]> exportAllPdf() {
    byte[] bytes = noteService.exportAllPdf();
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=notes.pdf")
      .contentType(MediaType.APPLICATION_PDF)
      .body(bytes);
  }

  @GetMapping("/export/excel")
  public ResponseEntity<byte[]> exportAllExcel() {
    byte[] bytes = noteService.exportAllExcel();
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=notes.xlsx")
      .contentType(MediaType.APPLICATION_OCTET_STREAM)
      .body(bytes);
  }

  @GetMapping("/{noteId}/attachments/{attachmentId}")
  public ResponseEntity<Resource> downloadAttachment(@PathVariable Long noteId, @PathVariable Long attachmentId) throws Exception {
    AttachmentDownloadDto attachment = noteService.getAttachment(noteId, attachmentId);
    String filePath = attachment.getFilePath();
    Path file = fileStorageService.load(filePath);
    Resource resource = new UrlResource(file.toUri());
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + attachment.getOriginalName())
      .contentType(MediaType.parseMediaType(attachment.getFileType() != null ? attachment.getFileType() : MediaType.APPLICATION_OCTET_STREAM_VALUE))
      .body(resource);
  }
}
