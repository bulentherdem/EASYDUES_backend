package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.UnitTenantDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.model.Unit;
import com.easyapps.easydues.model.UnitTenant;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.UnitRepository;
import com.easyapps.easydues.repository.UnitTenantRepository;
import com.easyapps.easydues.service.ServiceAuditHelper;
import com.easyapps.easydues.service.UnitTenantService;
import com.easyapps.easydues.util.ApiResponseHelper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UnitTenantServiceImpl implements UnitTenantService {

    private final UnitTenantRepository tenantRepository;
    private final UnitRepository unitRepository;
    private final ServiceAuditHelper auditHelper;
    private final ApiResponseHelper apiResponseHelper;

    @Override
    @Transactional
    public ApiResponseDTO addTenantToUnit(Long unitId, UnitTenantDTO tenantDTO) {
        try {
            Unit unit = unitRepository.findById(unitId)
                    .orElseThrow(() -> new ApiRequestException(
                            "UNIT_NOT_FOUND",
                            "Unit not found with id " + unitId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            UnitTenant tenant = mapDTOToTenant(tenantDTO);
            tenant.setUnit(unit);

            UnitTenant saved = tenantRepository.save(tenant);
            List<Object> dataList = Collections.singletonList(mapTenantToDTO(saved));

            return apiResponseHelper.buildSuccess(
                    "TENANT_CREATED",
                    "Tenant created successfully",
                    dataList
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "ADD_TENANT_ERROR",
                    "Error adding tenant",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO updateTenant(Long tenantId, UnitTenantDTO tenantDTO) {
        try {
            UnitTenant existing = tenantRepository.findById(tenantId)
                    .orElseThrow(() -> new ApiRequestException(
                            "TENANT_NOT_FOUND",
                            "Tenant not found with id " + tenantId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            existing.setFullName(tenantDTO.getFullName());
            existing.setEmail(tenantDTO.getEmail());
            existing.setMoveInDate(tenantDTO.getMoveInDate());

            auditHelper.setChangedFields(existing);
            UnitTenant updated = tenantRepository.save(existing);
            List<Object> dataList = Collections.singletonList(mapTenantToDTO(updated));

            return apiResponseHelper.buildSuccess(
                    "TENANT_UPDATED",
                    "Tenant updated successfully",
                    dataList
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "UPDATE_TENANT_ERROR",
                    "Error updating tenant",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO deleteTenant(Long tenantId) {
        try {
            UnitTenant existing = tenantRepository.findById(tenantId)
                    .orElseThrow(() -> new ApiRequestException(
                            "TENANT_NOT_FOUND",
                            "Tenant not found with id " + tenantId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            existing.setRecStatusCode((byte) RecordStatus.DELETED.getCode());
            auditHelper.setChangedFields(existing);
            tenantRepository.save(existing);

            List<Object> dataList = Collections.singletonList("Deleted");

            return apiResponseHelper.buildSuccess(
                    "TENANT_DELETED",
                    "Tenant deleted successfully",
                    dataList
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "DELETE_TENANT_ERROR",
                    "Error deleting tenant",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    private UnitTenantDTO mapTenantToDTO(UnitTenant tenant) {
        UnitTenantDTO dto = new UnitTenantDTO();
        dto.setId(tenant.getId());
        dto.setFullName(tenant.getFullName());
        dto.setEmail(tenant.getEmail());
        dto.setMoveInDate(tenant.getMoveInDate());
        return dto;
    }

    private UnitTenant mapDTOToTenant(UnitTenantDTO dto) {
        UnitTenant tenant = new UnitTenant();
        tenant.setId(dto.getId());
        tenant.setFullName(dto.getFullName());
        tenant.setEmail(dto.getEmail());
        tenant.setMoveInDate(dto.getMoveInDate());
        return tenant;
    }
}
