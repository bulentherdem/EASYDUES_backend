package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.FeeTypeDTO;

public interface FeeTypeService {

	ApiResponseDTO getActiveFeeTypes();

	ApiResponseDTO addFeeType(FeeTypeDTO dto);

	ApiResponseDTO getFeeTypeById(Long id);

	ApiResponseDTO updateFeeType(Long id, FeeTypeDTO dto);

	ApiResponseDTO deleteFeeType(Long id);
	
   
}
