package com.enotes.util;

import com.enotes.dto.*;
import com.enotes.entity.Attachment;
import com.enotes.entity.Category;
import com.enotes.entity.Note;
import com.enotes.entity.Todo;

import java.util.List;
import java.util.stream.Collectors;

public class DtoMapper {
  private DtoMapper() {
  }

  public static CategoryDto toCategoryDto(Category category) {
    if (category == null) return null;
    return CategoryDto.builder().id(category.getId()).name(category.getName()).build();
  }

  public static AttachmentDto toAttachmentDto(Attachment attachment, String downloadUrl) {
    return AttachmentDto.builder()
      .id(attachment.getId())
      .originalName(attachment.getOriginalName())
      .fileType(attachment.getFileType())
      .downloadUrl(downloadUrl)
      .build();
  }

  public static NoteDto toNoteDto(Note note, List<AttachmentDto> attachments) {
    return NoteDto.builder()
      .id(note.getId())
      .title(note.getTitle())
      .content(note.getContent())
      .favorite(note.isFavorite())
      .category(toCategoryDto(note.getCategory()))
      .attachments(attachments)
      .createdAt(note.getCreatedAt())
      .updatedAt(note.getUpdatedAt())
      .build();
  }

  public static TodoDto toTodoDto(Todo todo) {
    return TodoDto.builder()
      .id(todo.getId())
      .title(todo.getTitle())
      .description(todo.getDescription())
      .status(todo.getStatus())
      .priority(todo.getPriority())
      .reminderTime(todo.getReminderTime())
      .reminderSent(todo.isReminderSent())
      .build();
  }

  public static List<TodoDto> toTodoDtos(List<Todo> todos) {
    return todos.stream().map(DtoMapper::toTodoDto).collect(Collectors.toList());
  }
}
