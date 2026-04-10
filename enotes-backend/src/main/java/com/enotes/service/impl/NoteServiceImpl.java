package com.enotes.service.impl;

import com.enotes.dto.*;
import com.enotes.entity.Attachment;
import com.enotes.entity.Category;
import com.enotes.entity.Note;
import com.enotes.entity.User;
import com.enotes.exception.ResourceNotFoundException;
import com.enotes.repository.AttachmentRepository;
import com.enotes.repository.CategoryRepository;
import com.enotes.repository.NoteRepository;
import com.enotes.service.NoteService;
import com.enotes.service.UserService;
import com.enotes.util.DtoMapper;
import com.enotes.util.FileStorageService;
import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteServiceImpl implements NoteService {
  private final NoteRepository noteRepository;
  private final CategoryRepository categoryRepository;
  private final AttachmentRepository attachmentRepository;
  private final UserService userService;
  private final FileStorageService fileStorageService;

  public NoteServiceImpl(NoteRepository noteRepository,
                         CategoryRepository categoryRepository,
                         AttachmentRepository attachmentRepository,
                         UserService userService,
                         FileStorageService fileStorageService) {
    this.noteRepository = noteRepository;
    this.categoryRepository = categoryRepository;
    this.attachmentRepository = attachmentRepository;
    this.userService = userService;
    this.fileStorageService = fileStorageService;
  }

  @Override
  @CacheEvict(value = "notes", key = "#root.target.userService.getCurrentUser().id")
  public NoteDto create(NoteCreateRequest request, List<MultipartFile> files) {
    User user = userService.getCurrentUser();
    Category category = null;
    if (request.getCategoryId() != null) {
      category = categoryRepository.findById(request.getCategoryId())
        .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    Note note = Note.builder()
      .title(request.getTitle())
      .content(request.getContent())
      .favorite(request.isFavorite())
      .category(category)
      .user(user)
      .createdAt(Instant.now())
      .updatedAt(Instant.now())
      .build();

    Note saved = noteRepository.save(note);
    if (files != null) {
      for (MultipartFile file : files) {
        String path = fileStorageService.store(file);
        Attachment attachment = Attachment.builder()
          .filePath(path)
          .fileType(file.getContentType())
          .originalName(file.getOriginalFilename())
          .note(saved)
          .build();
        attachmentRepository.save(attachment);
        saved.getAttachments().add(attachment);
      }
    }

    return toDto(saved);
  }

  @Override
  @CacheEvict(value = "notes", key = "#root.target.userService.getCurrentUser().id")
  public NoteDto update(Long id, NoteCreateRequest request) {
    Note note = getNoteOwned(id);
    if (request.getCategoryId() != null) {
      Category category = categoryRepository.findById(request.getCategoryId())
        .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
      note.setCategory(category);
    }
    note.setTitle(request.getTitle());
    note.setContent(request.getContent());
    note.setFavorite(request.isFavorite());
    note.setUpdatedAt(Instant.now());
    return toDto(noteRepository.save(note));
  }

  @Override
  @CacheEvict(value = "notes", key = "#root.target.userService.getCurrentUser().id")
  public void delete(Long id) {
    Note note = getNoteOwned(id);
    noteRepository.delete(note);
  }

  @Override
  @Cacheable(value = "notes", key = "#root.target.userService.getCurrentUser().id + ':' + #id")
  public NoteDto get(Long id) {
    return toDto(getNoteOwned(id));
  }

  @Override
  public PageResponse<NoteDto> list(int page, int size) {
    User user = userService.getCurrentUser();
    Page<Note> notes = noteRepository.findByUser(user, PageRequest.of(page, size, Sort.by("updatedAt").descending()));
    return toPageResponse(notes);
  }

  @Override
  public PageResponse<NoteDto> search(String q, int page, int size) {
    User user = userService.getCurrentUser();
    Page<Note> notes = noteRepository.search(user, q, PageRequest.of(page, size, Sort.by("updatedAt").descending()));
    return toPageResponse(notes);
  }

  @Override
  public PageResponse<NoteDto> favorites(int page, int size) {
    User user = userService.getCurrentUser();
    Page<Note> notes = noteRepository.findByUserAndFavoriteTrue(user, PageRequest.of(page, size, Sort.by("updatedAt").descending()));
    return toPageResponse(notes);
  }

  @Override
  @CacheEvict(value = "notes", key = "#root.target.userService.getCurrentUser().id")
  public NoteDto toggleFavorite(Long id) {
    Note note = getNoteOwned(id);
    note.setFavorite(!note.isFavorite());
    note.setUpdatedAt(Instant.now());
    return toDto(noteRepository.save(note));
  }

  @Override
  @CacheEvict(value = "notes", key = "#root.target.userService.getCurrentUser().id")
  public NoteDto copy(Long id) {
    Note note = getNoteOwned(id);
    Note copy = Note.builder()
      .title(note.getTitle() + " (Copy)")
      .content(note.getContent())
      .favorite(false)
      .category(note.getCategory())
      .user(note.getUser())
      .createdAt(Instant.now())
      .updatedAt(Instant.now())
      .build();
    Note saved = noteRepository.save(copy);
    return toDto(saved);
  }

  @Override
  public byte[] exportSinglePdf(Long id) {
    Note note = getNoteOwned(id);
    return buildPdf(List.of(note));
  }

  @Override
  public byte[] exportSingleExcel(Long id) {
    Note note = getNoteOwned(id);
    return buildExcel(List.of(note));
  }

  @Override
  public byte[] exportAllPdf() {
    User user = userService.getCurrentUser();
    List<Note> notes = noteRepository.findAllByUser(user);
    return buildPdf(notes);
  }

  @Override
  public byte[] exportAllExcel() {
    User user = userService.getCurrentUser();
    List<Note> notes = noteRepository.findAllByUser(user);
    return buildExcel(notes);
  }

  @Override
  public AttachmentDownloadDto getAttachment(Long noteId, Long attachmentId) {
    Note note = getNoteOwned(noteId);
    Attachment attachment = note.getAttachments().stream()
      .filter(att -> att.getId().equals(attachmentId))
      .findFirst()
      .orElseThrow(() -> new ResourceNotFoundException("Attachment not found"))
      ;
    return AttachmentDownloadDto.builder()
      .filePath(attachment.getFilePath())
      .originalName(attachment.getOriginalName())
      .fileType(attachment.getFileType())
      .build();
  }

  private Note getNoteOwned(Long id) {
    User user = userService.getCurrentUser();
    Note note = noteRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Note not found"));
    if (!note.getUser().getId().equals(user.getId())) {
      throw new ResourceNotFoundException("Note not found");
    }
    return note;
  }

  private NoteDto toDto(Note note) {
    List<AttachmentDto> attachments = note.getAttachments().stream()
      .map(att -> DtoMapper.toAttachmentDto(att, "/api/notes/" + note.getId() + "/attachments/" + att.getId()))
      .collect(Collectors.toList());
    return DtoMapper.toNoteDto(note, attachments);
  }

  private PageResponse<NoteDto> toPageResponse(Page<Note> page) {
    List<NoteDto> content = page.getContent().stream().map(this::toDto).collect(Collectors.toList());
    return PageResponse.<NoteDto>builder()
      .content(content)
      .page(page.getNumber())
      .size(page.getSize())
      .totalElements(page.getTotalElements())
      .totalPages(page.getTotalPages())
      .build();
  }

  private byte[] buildPdf(List<Note> notes) {
    try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
      Document document = new Document();
      PdfWriter.getInstance(document, out);
      document.open();
      document.add(new Paragraph("E-Notes Export"));
      document.add(new Paragraph(" "));
      for (Note note : notes) {
        document.add(new Paragraph("Title: " + note.getTitle()));
        document.add(new Paragraph("Content: " + note.getContent()));
        document.add(new Paragraph("Category: " + (note.getCategory() != null ? note.getCategory().getName() : "-")));
        document.add(new Paragraph("Favorite: " + note.isFavorite()));
        document.add(new Paragraph(" "));
      }
      document.close();
      return out.toByteArray();
    } catch (Exception e) {
      return new byte[0];
    }
  }

  private byte[] buildExcel(List<Note> notes) {
    try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
      Sheet sheet = workbook.createSheet("notes");
      Row header = sheet.createRow(0);
      header.createCell(0).setCellValue("Title");
      header.createCell(1).setCellValue("Content");
      header.createCell(2).setCellValue("Category");
      header.createCell(3).setCellValue("Favorite");
      int rowIdx = 1;
      for (Note note : notes) {
        Row row = sheet.createRow(rowIdx++);
        row.createCell(0).setCellValue(note.getTitle());
        row.createCell(1).setCellValue(note.getContent());
        row.createCell(2).setCellValue(note.getCategory() != null ? note.getCategory().getName() : "-");
        row.createCell(3).setCellValue(note.isFavorite());
      }
      workbook.write(out);
      return out.toByteArray();
    } catch (Exception e) {
      return new byte[0];
    }
  }
}
