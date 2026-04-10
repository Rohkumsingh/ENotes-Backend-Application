package com.enotes.service;

import com.enotes.dto.AttachmentDownloadDto;
import com.enotes.dto.NoteCreateRequest;
import com.enotes.dto.NoteDto;
import com.enotes.dto.PageResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface NoteService {
  NoteDto create(NoteCreateRequest request, List<MultipartFile> files);
  NoteDto update(Long id, NoteCreateRequest request);
  void delete(Long id);
  NoteDto get(Long id);
  PageResponse<NoteDto> list(int page, int size);
  PageResponse<NoteDto> search(String q, int page, int size);
  PageResponse<NoteDto> favorites(int page, int size);
  NoteDto toggleFavorite(Long id);
  NoteDto copy(Long id);
  byte[] exportSinglePdf(Long id);
  byte[] exportSingleExcel(Long id);
  byte[] exportAllPdf();
  byte[] exportAllExcel();
  AttachmentDownloadDto getAttachment(Long noteId, Long attachmentId);
}
