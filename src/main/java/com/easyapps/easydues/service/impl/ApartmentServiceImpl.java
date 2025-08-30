package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.ApartmentDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.mapper.ApartmentMapper;
import com.easyapps.easydues.model.Apartment;
import com.easyapps.easydues.model.Unit;
import com.easyapps.easydues.model.User;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.ApartmentRepository;
import com.easyapps.easydues.repository.UnitOwnerRepository;
import com.easyapps.easydues.repository.UnitRepository;
import com.easyapps.easydues.repository.UnitTenantRepository;
import com.easyapps.easydues.repository.UserRepository;
import com.easyapps.easydues.service.ApartmentService;
import com.easyapps.easydues.service.ServiceAuditHelper;
import com.easyapps.easydues.util.ApiResponseHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApartmentServiceImpl implements ApartmentService {

    private final ApartmentRepository apartmentRepository;
    private final UnitRepository unitRepository;
    private final UserRepository userRepository;
    private final UnitOwnerRepository unitOwnerRepository;
    private final UnitTenantRepository unitTenantRepository;
    private final ServiceAuditHelper auditHelper;
    private final ApartmentMapper mapper;
    private final ApiResponseHelper apiResponseHelper;

    @Override
    public ApiResponseDTO getActiveApartments() {
        try {
            List<Apartment> apartments = apartmentRepository.findByRecStatusCode(RecordStatus.ACTIVE.getCode());

            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            User manager = userRepository.findByEmail(username)
                    .orElseThrow(() -> new ApiRequestException(
                            "MANAGER_NOT_FOUND",
                            "Manager not found",
                            HttpStatus.BAD_REQUEST
                    ));

            List<ApartmentDTO> dtoList = apartments.stream()
                    .filter(a -> a.getManager() != null && a.getManager().getId().equals(manager.getId()))
                    .map(mapper::toDTO)
                    .collect(Collectors.toList());

            return apiResponseHelper.buildSuccess(
                    "APARTMENTS_RETRIEVED",
                    "Active apartments retrieved successfully",
                    dtoList != null ? new ArrayList<>(dtoList) : Collections.emptyList()
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_APARTMENTS_ERROR",
                    "Error retrieving apartments",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO addApartment(ApartmentDTO dto) {
        try {
            Apartment apt = mapper.toEntity(dto);

            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            User manager = userRepository.findByEmail(username)
                    .orElseThrow(() -> new ApiRequestException(
                            "MANAGER_NOT_FOUND",
                            "Manager not found",
                            HttpStatus.BAD_REQUEST
                    ));

            apt.setManager(manager);
            apt.setTotalDuesAmount(BigDecimal.ZERO);
            apt.setRecStatusCode(RecordStatus.ACTIVE.getCode());
            apt.setCreatedBy(username);

            Apartment saved = apartmentRepository.save(apt);

            int unitCount = saved.getNumberOfUnits() != null ? saved.getNumberOfUnits() : 0;
            List<Unit> units = new ArrayList<>();
            for (int i = 1; i <= unitCount; i++) {
                Unit unit = new Unit();
                unit.setUnitNumber(i);
                unit.setApartment(saved);
                unit.setTotalDebt(BigDecimal.ZERO);
                unit.setTotalPayment(BigDecimal.ZERO);
                unit.setRecStatusCode(RecordStatus.ACTIVE.getCode());
                units.add(unit);
            }
            unitRepository.saveAll(units);

            return apiResponseHelper.buildSuccess(
                    "APARTMENT_CREATED",
                    "Apartment created successfully",
                    Collections.singletonList(mapper.toDTO(saved))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "CREATE_APARTMENT_ERROR",
                    "Error creating apartment",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public ApiResponseDTO getApartmentById(Long id) {
        try {
            Apartment apartment = apartmentRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "APARTMENT_NOT_FOUND",
                            "Apartment not found",
                            HttpStatus.NOT_FOUND
                    ));

            return apiResponseHelper.buildSuccess(
                    "APARTMENT_RETRIEVED",
                    "Apartment retrieved successfully",
                    Collections.singletonList(mapper.toDTO(apartment))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_APARTMENT_ERROR",
                    "Error retrieving apartment",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO updateApartment(Long id, ApartmentDTO dto) {
        try {
            Apartment existing = apartmentRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "APARTMENT_NOT_FOUND",
                            "Apartment not found",
                            HttpStatus.NOT_FOUND
                    ));

            List<Unit> existingUnits = unitRepository.findByApartmentIdOrderByUnitNumberAsc(existing.getId());
            int oldCount = existingUnits.size();
            int newCount = dto.getNumberOfUnits();

            existing.setName(dto.getName());
            existing.setBlockName(dto.getBlockName());
            existing.setAddress(dto.getAddress());
            existing.setCountryCode(dto.getCountryCode());
            existing.setCurrency(dto.getCurrency());
            existing.setNumberOfUnits(newCount);

            auditHelper.setChangedFields(existing);

            Apartment updated = apartmentRepository.save(existing);

            if (newCount > oldCount) {
                Set<Integer> existingNumbers = existingUnits.stream()
                        .map(Unit::getUnitNumber)
                        .collect(Collectors.toSet());
                int nextNumber = 1;
                while (existingNumbers.size() < newCount) {
                    if (!existingNumbers.contains(nextNumber)) {
                        Unit newUnit = new Unit();
                        newUnit.setApartment(updated);
                        newUnit.setUnitNumber(nextNumber);
                        newUnit.setRecStatusCode(RecordStatus.ACTIVE.getCode());
                        unitRepository.save(newUnit);
                        existingNumbers.add(nextNumber);
                    }
                    nextNumber++;
                }
            } else if (newCount < oldCount) {
                List<Unit> sortedDesc = existingUnits.stream()
                        .sorted(Comparator.comparing(Unit::getUnitNumber).reversed())
                        .collect(Collectors.toList());
                List<Unit> unitsToDelete = sortedDesc.subList(0, oldCount - newCount);
                unitRepository.deleteAll(unitsToDelete);
            }

            return apiResponseHelper.buildSuccess(
                    "APARTMENT_UPDATED",
                    "Apartment updated successfully",
                    Collections.singletonList(mapper.toDTO(updated))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "UPDATE_APARTMENT_ERROR",
                    "Error updating apartment",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO deleteApartment(Long id) {
        try {
            Apartment existing = apartmentRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "APARTMENT_NOT_FOUND",
                            "Apartment not found",
                            HttpStatus.NOT_FOUND
                    ));

            boolean hasOwners = unitOwnerRepository.existsByUnit_ApartmentIdAndRecStatusCodeNot(id, RecordStatus.DELETED.getCode());
            boolean hasTenants = unitTenantRepository.existsByUnit_ApartmentIdAndRecStatusCodeNot(id, RecordStatus.DELETED.getCode());

            if (hasOwners || hasTenants) {
                throw new ApiRequestException(
                        "APARTMENT_DELETE_ERROR",
                        "Cannot delete apartment with registered owners or tenants",
                        HttpStatus.BAD_REQUEST
                );
            }

            existing.setRecStatusCode(RecordStatus.DELETED.getCode());
            auditHelper.setChangedFields(existing);
            apartmentRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "APARTMENT_DELETED",
                    "Apartment deleted successfully",
                    Collections.singletonList("Deleted")
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "DELETE_APARTMENT_ERROR",
                    "Error deleting apartment",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
