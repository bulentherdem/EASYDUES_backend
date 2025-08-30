package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.UnitOwnerDTO;

public interface UnitOwnerService {

	ApiResponseDTO addOwnerToUnit(Long unitId, UnitOwnerDTO ownerDTO);

	ApiResponseDTO updateOwner(Long ownerId, UnitOwnerDTO ownerDTO);

	ApiResponseDTO deleteOwner(Long ownerId);

}
