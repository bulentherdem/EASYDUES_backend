package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.UnitDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.mapper.UnitMapper;
import com.easyapps.easydues.model.Apartment;
import com.easyapps.easydues.model.Unit;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.ApartmentRepository;
import com.easyapps.easydues.repository.UnitRepository;
import com.easyapps.easydues.service.ServiceAuditHelper;
import com.easyapps.easydues.service.UnitService;
import com.easyapps.easydues.util.ApiResponseHelper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Collections;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UnitServiceImpl implements UnitService {

    private final UnitRepository unitRepository;
    private final ApartmentRepository apartmentRepository;
    private final UnitMapper unitMapper;
    private final ServiceAuditHelper auditHelper;
    private final ApiResponseHelper apiResponseHelper;

    @Override
    public ApiResponseDTO getUnitWithDetails(Long id) {
        try {
            Unit unit = unitRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "UNIT_NOT_FOUND",
                            "Unit not found with id " + id,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            return apiResponseHelper.buildSuccess(
                    "UNIT_RETRIEVED",
                    "Unit retrieved successfully",
                    Collections.singletonList(unitMapper.toDTO(unit))
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_UNIT_ERROR",
                    "Error retrieving unit",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO addUnitToApartment(Long apartmentId, UnitDTO unitDto) {
        try {
            Apartment apartment = apartmentRepository.findById(apartmentId)
                    .orElseThrow(() -> new ApiRequestException(
                            "APARTMENT_NOT_FOUND",
                            "Apartment not found with id " + apartmentId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            Unit unit = unitMapper.toEntity(unitDto);
            unit.setApartment(apartment);

            Unit savedUnit = unitRepository.save(unit);
            return apiResponseHelper.buildSuccess(
                    "UNIT_CREATED",
                    "Unit created successfully",
                    Collections.singletonList(unitMapper.toDTO(savedUnit))
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "ADD_UNIT_ERROR",
                    "Error adding unit",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO updateUnit(Long id, UnitDTO unitDTO) {
        try {
            Unit existing = unitRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "UNIT_NOT_FOUND",
                            "Unit not found with id " + id,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            existing.setUnitNumber(unitDTO.getUnitNumber());
            existing.setTotalDebt(unitDTO.getTotalDebt());
            existing.setTotalPayment(unitDTO.getTotalPayment());

            auditHelper.setChangedFields(existing);
            Unit updated = unitRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "UNIT_UPDATED",
                    "Unit updated successfully",
                    Collections.singletonList(unitMapper.toDTO(updated))
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "UPDATE_UNIT_ERROR",
                    "Error updating unit",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO deleteUnit(Long id) {
        try {
            Unit existing = unitRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "UNIT_NOT_FOUND",
                            "Unit not found with id " + id,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            existing.setRecStatusCode(RecordStatus.DELETED.getCode());
            auditHelper.setChangedFields(existing);
            unitRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "UNIT_DELETED",
                    "Unit deleted successfully",
                    Collections.emptyList()
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "DELETE_UNIT_ERROR",
                    "Error deleting unit",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public ApiResponseDTO getUnitsByApartmentId(Long apartmentId) {
        try {
            Apartment apartment = apartmentRepository.findById(apartmentId)
                    .orElseThrow(() -> new ApiRequestException(
                            "APARTMENT_NOT_FOUND",
                            "Apartment not found with id " + apartmentId,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    ));

            List<Unit> units = unitRepository.findByApartment(apartment, Sort.by("unitNumber").ascending());
            List<Object> dtoList = units.stream()
                                        .map(unitMapper::toDTO)
                                        .collect(Collectors.toList());

            return apiResponseHelper.buildSuccess(
                    "UNITS_RETRIEVED",
                    "Units retrieved successfully",
                    dtoList
            );
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_UNITS_ERROR",
                    "Error retrieving units",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
