package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.AnnouncementDTO;
import com.easyapps.easydues.mapper.AnnouncementMapper;
import com.easyapps.easydues.model.Announcement;
import com.easyapps.easydues.model.Apartment;
import com.easyapps.easydues.model.User;
import com.easyapps.easydues.model.enums.AnnouncementStatus;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.AnnouncementRepository;
import com.easyapps.easydues.repository.ApartmentRepository;
import com.easyapps.easydues.repository.UserRepository;
import com.easyapps.easydues.service.AnnouncementService;
import com.easyapps.easydues.service.ServiceAuditHelper;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.util.ApiResponseHelper;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnnouncementServiceImpl implements AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final UserRepository userRepository;
    private final ApartmentRepository apartmentRepository;
    private final AnnouncementMapper mapper;
    private final ServiceAuditHelper auditHelper;
    private final ApiResponseHelper apiResponseHelper;

    @Override
    public ApiResponseDTO getAllAnnouncements() {
        try {
            List<Announcement> announcements = announcementRepository.findByRecStatusCode(
                    RecordStatus.ACTIVE.getCode()
            );

            String username = SecurityContextHolder.getContext().getAuthentication().getName();

            User manager = userRepository.findByEmail(username)
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "MANAGER_USER_NOT_FOUND",
                                    "Manager account does not exist or is unavailable.",
                                    HttpStatus.BAD_REQUEST
                            )
                    );

            List<Object> dtoList = announcements.stream()
                    .filter(a -> a.getManager() != null && a.getManager().getId().equals(manager.getId()))
                    .map(a -> {
                        AnnouncementDTO dto = mapper.toDTO(a);
                        dto.setApartmentName(a.getApartment() != null ? a.getApartment().getName() : null);
                        return (Object) dto; // Cast to Object
                    })
                    .collect(Collectors.toList());

            return apiResponseHelper.buildSuccess(
                    "ANNOUNCEMENTS_RETRIEVED",
                    "Announcements retrieved successfully",
                    dtoList != null ? dtoList : Collections.emptyList()
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_ANNOUNCEMENTS_ERROR",
                    "Error retrieving announcements",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }


    @Override
    @Transactional
    public ApiResponseDTO addAnnouncement(AnnouncementDTO dto) {
        try {
            Announcement announcement = mapper.toEntity(dto);

            String username = SecurityContextHolder.getContext().getAuthentication().getName();

            User manager = userRepository.findByEmail(username)
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "MANAGER_USER_NOT_FOUND",
                                    "Manager account does not exist or is unavailable.",
                                    HttpStatus.BAD_REQUEST
                            )
                    );

            Apartment apartment = apartmentRepository.findById(dto.getApartmentId())
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "APARTMENT_NOT_FOUND",
                                    "Apartment does not exist or is unavailable.",
                                    HttpStatus.BAD_REQUEST
                            )
                    );

            announcement.setManager(manager);
            announcement.setApartment(apartment);
            announcement.setRecStatusCode(RecordStatus.ACTIVE.getCode());
            announcement.setStatus(AnnouncementStatus.DRAFT);
            announcement.setAnnouncementDate(Instant.now());
            announcement.setCreatedBy(username);

            Announcement saved = announcementRepository.save(announcement);

            return apiResponseHelper.buildSuccess(
                    "ANNOUNCEMENT_CREATED",
                    "Announcement created successfully",
                    List.of(mapper.toDTO(saved))  
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "CREATE_ANNOUNCEMENT_ERROR",
                    "Error creating announcement",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public ApiResponseDTO getAnnouncementById(Long id) {
        try {
            Announcement announcement = announcementRepository.findById(id)
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "ANNOUNCEMENT_NOT_FOUND",
                                    "Announcement not found",
                                    HttpStatus.NOT_FOUND
                            )
                    );

            return apiResponseHelper.buildSuccess(
                    "ANNOUNCEMENT_RETRIEVED",
                    "Announcement retrieved successfully",
                    List.of(mapper.toDTO(announcement))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_ANNOUNCEMENT_ERROR",
                    "Error retrieving announcement",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO updateAnnouncement(Long id, AnnouncementDTO dto) {
        try {
            Announcement existing = announcementRepository.findById(id)
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "ANNOUNCEMENT_NOT_FOUND",
                                    "Announcement not found",
                                    HttpStatus.NOT_FOUND
                            )
                    );

            existing.setTitle(dto.getTitle());
            existing.setContent(dto.getContent());

            if (existing.getStatus() == AnnouncementStatus.DRAFT) {
                existing.setAnnouncementDate(Instant.now());
            }

            auditHelper.setChangedFields(existing);

            Announcement updated = announcementRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "ANNOUNCEMENT_UPDATED",
                    "Announcement updated successfully",
                    List.of(mapper.toDTO(updated))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "UPDATE_ANNOUNCEMENT_ERROR",
                    "Error updating announcement",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO removeOrArchiveAnnouncement(Long id) {
        try {
            Announcement existing = announcementRepository.findById(id)
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "ANNOUNCEMENT_NOT_FOUND",
                                    "Announcement not found",
                                    HttpStatus.NOT_FOUND
                            )
                    );

            if (existing.getStatus() == AnnouncementStatus.PUBLISHED) {
                existing.setStatus(AnnouncementStatus.ARCHIVED);
            } else {
                existing.setRecStatusCode(RecordStatus.DELETED.getCode());
            }

            auditHelper.setChangedFields(existing);
            announcementRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "ANNOUNCEMENT_REMOVED",
                    "Announcement removed or archived successfully",
                    Collections.emptyList()  // ✅ null yok
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "REMOVE_ANNOUNCEMENT_ERROR",
                    "Error removing announcement",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO publishAnnouncement(Long id) {
        try {
            Announcement existing = announcementRepository.findById(id)
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "ANNOUNCEMENT_NOT_FOUND",
                                    "Announcement not found",
                                    HttpStatus.NOT_FOUND
                            )
                    );

            existing.setStatus(AnnouncementStatus.PUBLISHED);
            existing.setAnnouncementDate(Instant.now());

            auditHelper.setChangedFields(existing);

            Announcement updated = announcementRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "ANNOUNCEMENT_PUBLISHED",
                    "Announcement published successfully",
                    List.of(mapper.toDTO(updated))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "PUBLISH_ANNOUNCEMENT_ERROR",
                    "Error publishing announcement",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO archiveAnnouncement(Long id) {
        try {
            Announcement existing = announcementRepository.findById(id)
                    .orElseThrow(() ->
                            new ApiRequestException(
                                    "ANNOUNCEMENT_NOT_FOUND",
                                    "Announcement not found",
                                    HttpStatus.NOT_FOUND
                            )
                    );

            existing.setStatus(AnnouncementStatus.ARCHIVED);

            auditHelper.setChangedFields(existing);

            Announcement updated = announcementRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "ANNOUNCEMENT_ARCHIVED",
                    "Announcement archived successfully",
                    List.of(mapper.toDTO(updated))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "ARCHIVE_ANNOUNCEMENT_ERROR",
                    "Error archiving announcement",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
