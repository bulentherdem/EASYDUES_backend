package com.easyapps.easydues.controller;

import com.easyapps.easydues.dto.AnnouncementDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.service.AnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;

    /** Tüm duyuruları listele */
    @GetMapping
    public ResponseEntity<ApiResponseDTO> getAnnouncements() {
        ApiResponseDTO response = announcementService.getAllAnnouncements();
        return ResponseEntity
                .status(response.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }

    /** Yeni duyuru ekle */
    @PostMapping
    public ResponseEntity<ApiResponseDTO> createAnnouncement(@RequestBody AnnouncementDTO dto) {
        ApiResponseDTO response = announcementService.addAnnouncement(dto);
        return ResponseEntity
                .status(response.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }

    /** Duyuru güncelle */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> updateAnnouncement(@PathVariable Long id,
                                                             @RequestBody AnnouncementDTO dto) {
        ApiResponseDTO response = announcementService.updateAnnouncement(id, dto);
        return ResponseEntity
                .status(response.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }

    /** Duyuru sil veya arşive taşı */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> deleteAnnouncement(@PathVariable Long id) {
        ApiResponseDTO response = announcementService.removeOrArchiveAnnouncement(id);
        return ResponseEntity
                .status(response.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }

    /** Tek duyuru getir */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> getAnnouncement(@PathVariable Long id) {
        ApiResponseDTO response = announcementService.getAnnouncementById(id);
        return ResponseEntity
                .status(response.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }

    /** Duyuruyu yayınla */
    @PutMapping("/{id}/publish")
    public ResponseEntity<ApiResponseDTO> publishAnnouncement(@PathVariable Long id) {
        ApiResponseDTO response = announcementService.publishAnnouncement(id);
        return ResponseEntity
                .status(response.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }

    /** Duyuruyu arşive taşı */
    @PutMapping("/{id}/archive")
    public ResponseEntity<ApiResponseDTO> archiveAnnouncement(@PathVariable Long id) {
        ApiResponseDTO response = announcementService.archiveAnnouncement(id);
        return ResponseEntity
                .status(response.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }
}
