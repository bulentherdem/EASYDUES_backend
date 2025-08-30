package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.UnitTenantDTO;

public interface UnitTenantService {

	ApiResponseDTO addTenantToUnit(Long unitId, UnitTenantDTO tenantDTO);

	ApiResponseDTO updateTenant(Long tenantId, UnitTenantDTO tenantDTO);

	ApiResponseDTO deleteTenant(Long tenantId);

}
