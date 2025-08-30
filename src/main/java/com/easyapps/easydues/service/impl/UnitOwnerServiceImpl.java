package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.UnitOwnerDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.mapper.UnitOwnerMapper;
import com.easyapps.easydues.model.Unit;
import com.easyapps.easydues.model.UnitOwner;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.UnitOwnerRepository;
import com.easyapps.easydues.repository.UnitRepository;
import com.easyapps.easydues.service.ServiceAuditHelper;
import com.easyapps.easydues.service.UnitOwnerService;
import com.easyapps.easydues.util.ApiResponseHelper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UnitOwnerServiceImpl implements UnitOwnerService {

    private final UnitOwnerRepository ownerRepository;
    private final UnitRepository unitRepository;
    private final UnitOwnerMapper ownerMapper;
    private final ServiceAuditHelper auditHelper;
    private final ApiResponseHelper apiResponseHelper;

    @Override
    @Transactional
    public ApiResponseDTO addOwnerToUnit(Long unitId, UnitOwnerDTO ownerDTO) {
        try {
            Unit unit = unitRepository.findById(unitId)
                    .orElseThrow(() -> new ApiRequestException(
                            "UNIT_NOT_FOUND",
                            "Unit not found with id " + unitId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            UnitOwner owner = ownerMapper.toEntity(ownerDTO);
            owner.setUnit(unit);

            UnitOwner saved = ownerRepository.save(owner);
            return apiResponseHelper.buildSuccess(
                    "OWNER_CREATED",
                    "Owner added successfully",
                    Collections.singletonList(ownerMapper.toDTO(saved))
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "ADD_OWNER_ERROR",
                    "Error adding owner",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO updateOwner(Long ownerId, UnitOwnerDTO ownerDTO) {
        try {
            UnitOwner existing = ownerRepository.findById(ownerId)
                    .orElseThrow(() -> new ApiRequestException(
                            "OWNER_NOT_FOUND",
                            "Owner not found with id " + ownerId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            existing.setFullName(ownerDTO.getFullName());
            existing.setEmail(ownerDTO.getEmail());
            existing.setMoveInDate(ownerDTO.getMoveInDate());

            auditHelper.setChangedFields(existing);
            UnitOwner updated = ownerRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "OWNER_UPDATED",
                    "Owner updated successfully",
                    Collections.singletonList(ownerMapper.toDTO(updated))
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "UPDATE_OWNER_ERROR",
                    "Error updating owner",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO deleteOwner(Long ownerId) {
        try {
            UnitOwner existing = ownerRepository.findById(ownerId)
                    .orElseThrow(() -> new ApiRequestException(
                            "OWNER_NOT_FOUND",
                            "Owner not found with id " + ownerId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            existing.setRecStatusCode((byte) RecordStatus.DELETED.getCode());
            auditHelper.setChangedFields(existing);
            ownerRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "OWNER_DELETED",
                    "Owner deleted successfully",
                    Collections.emptyList()
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "DELETE_OWNER_ERROR",
                    "Error deleting owner",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
