package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.UnitDTO;

public interface UnitService {

	ApiResponseDTO getUnitWithDetails(Long id);

	ApiResponseDTO addUnitToApartment(Long apartmentId, UnitDTO unitDto);

	ApiResponseDTO updateUnit(Long id, UnitDTO unitDTO);

	ApiResponseDTO deleteUnit(Long id);

	ApiResponseDTO getUnitsByApartmentId(Long apartmentId);
   
}

