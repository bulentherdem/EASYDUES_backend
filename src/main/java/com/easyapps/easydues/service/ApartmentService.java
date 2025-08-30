package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApartmentDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;

public interface ApartmentService {

	ApiResponseDTO getActiveApartments();

	ApiResponseDTO addApartment(ApartmentDTO dto);

	ApiResponseDTO getApartmentById(Long id);

	ApiResponseDTO updateApartment(Long id, ApartmentDTO dto);

	ApiResponseDTO deleteApartment(Long id);



	

}
