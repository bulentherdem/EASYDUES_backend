package com.easyapps.easydues.service;


import com.easyapps.easydues.dto.AnnouncementDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;

public interface AnnouncementService {


	ApiResponseDTO getAllAnnouncements();

	ApiResponseDTO addAnnouncement(AnnouncementDTO dto);

	ApiResponseDTO getAnnouncementById(Long id);

	ApiResponseDTO removeOrArchiveAnnouncement(Long id);

	ApiResponseDTO publishAnnouncement(Long id);

	ApiResponseDTO archiveAnnouncement(Long id);

	ApiResponseDTO updateAnnouncement(Long id, AnnouncementDTO dto);


}
