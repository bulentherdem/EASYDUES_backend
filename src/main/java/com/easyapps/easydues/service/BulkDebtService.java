package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.BulkDebtDTO;

public interface BulkDebtService {


	ApiResponseDTO createBulkDebt(BulkDebtDTO dto);

	ApiResponseDTO getFilteredDebts(Integer year, Integer month, Long feeTypeId, Long apartmentId);

	ApiResponseDTO deleteBulkDebt(Long id);

	ApiResponseDTO createBulkDebtAndRespond(BulkDebtDTO dto);

	ApiResponseDTO deleteBulkDebtAndRespond(Long bulkDebtId);




}
