package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.FeeTypeDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.mapper.FeeTypeMapper;
import com.easyapps.easydues.model.FeeType;
import com.easyapps.easydues.model.User;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.FeeTypeRepository;
import com.easyapps.easydues.repository.UnitOwnerDebtRepository;
import com.easyapps.easydues.repository.UnitTenantDebtRepository;
import com.easyapps.easydues.repository.UserRepository;
import com.easyapps.easydues.service.FeeTypeService;
import com.easyapps.easydues.service.ServiceAuditHelper;
import com.easyapps.easydues.util.ApiResponseHelper;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeeTypeServiceImpl implements FeeTypeService {

    private final FeeTypeRepository feeTypeRepository;
    private final UnitOwnerDebtRepository ownerDebtRepository;
    private final UnitTenantDebtRepository tenantDebtRepository;
    private final UserRepository userRepository;
    private final ServiceAuditHelper auditHelper;
    private final FeeTypeMapper feeTypeMapper;
    private final ApiResponseHelper apiResponseHelper;

    @Override
    public ApiResponseDTO getActiveFeeTypes() {
        try {
            List<FeeType> feeTypes = feeTypeRepository.findByRecStatusCode(RecordStatus.ACTIVE.getCode());

            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            User manager = userRepository.findByEmail(username)
                    .orElseThrow(() -> new ApiRequestException(
                            "MANAGER_NOT_FOUND",
                            "Manager not found",
                            HttpStatus.BAD_REQUEST
                    ));

            List<FeeTypeDTO> dtoList = feeTypes.stream()
                    .filter(feeType -> feeType.getManager() != null && feeType.getManager().getId().equals(manager.getId()))
                    .map(feeTypeMapper::toDTO)
                    .collect(Collectors.toList());

            return apiResponseHelper.buildSuccess(
                    "FEE_TYPES_RETRIEVED",
                    "All active fee types retrieved successfully",
                    dtoList.stream().map(o -> (Object) o).collect(Collectors.toList())
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_FEE_TYPES_ERROR",
                    "Error retrieving fee types",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO addFeeType(FeeTypeDTO dto) {
        try {
            FeeType feeType = feeTypeMapper.toEntity(dto);

            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            User manager = userRepository.findByEmail(username)
                    .orElseThrow(() -> new ApiRequestException(
                            "MANAGER_NOT_FOUND",
                            "Manager not found",
                            HttpStatus.BAD_REQUEST
                    ));

            feeType.setManager(manager);
            feeType.setRecStatusCode(RecordStatus.ACTIVE.getCode());
            feeType.setCreatedBy(username);

            FeeType saved = feeTypeRepository.save(feeType);

            return apiResponseHelper.buildSuccess(
                    "FEE_TYPE_CREATED",
                    "Fee type created successfully",
                    Collections.singletonList(feeTypeMapper.toDTO(saved))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "CREATE_FEE_TYPE_ERROR",
                    "Error creating fee type",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public ApiResponseDTO getFeeTypeById(Long id) {
        try {
            FeeType feeType = feeTypeRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "FEE_TYPE_NOT_FOUND",
                            "Fee type not found with id " + id,
                            HttpStatus.NOT_FOUND
                    ));

            return apiResponseHelper.buildSuccess(
                    "FEE_TYPE_RETRIEVED",
                    "Fee type retrieved successfully",
                    Collections.singletonList(feeTypeMapper.toDTO(feeType))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_FEE_TYPE_ERROR",
                    "Error retrieving fee type",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO updateFeeType(Long id, FeeTypeDTO dto) {
        try {
            FeeType existing = feeTypeRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "FEE_TYPE_NOT_FOUND",
                            "Fee type not found with id " + id,
                            HttpStatus.NOT_FOUND
                    ));

            existing.setName(dto.getName());
            existing.setDescription(dto.getDescription());
            if (dto.getOccupantType() != null) {
                existing.setOccupantType(dto.getOccupantType());
            }

            auditHelper.setChangedFields(existing);
            FeeType updated = feeTypeRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "FEE_TYPE_UPDATED",
                    "Fee type updated successfully",
                    Collections.singletonList(feeTypeMapper.toDTO(updated))
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "UPDATE_FEE_TYPE_ERROR",
                    "Error updating fee type",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO deleteFeeType(Long id) {
        try {
            FeeType existing = feeTypeRepository.findById(id)
                    .orElseThrow(() -> new ApiRequestException(
                            "FEE_TYPE_NOT_FOUND",
                            "Fee type not found with id " + id,
                            HttpStatus.NOT_FOUND
                    ));

            boolean hasOwnerDebt = ownerDebtRepository.existsByFeeType(existing);
            if (hasOwnerDebt) {
                throw new ApiRequestException(
                        "FEE_TYPE_DELETE_ERROR",
                        "This fee type is used in owner debts and cannot be deleted",
                        HttpStatus.BAD_REQUEST
                );
            }

            boolean hasTenantDebt = tenantDebtRepository.existsByFeeType(existing);
            if (hasTenantDebt) {
                throw new ApiRequestException(
                        "FEE_TYPE_DELETE_ERROR",
                        "This fee type is used in tenant debts and cannot be deleted",
                        HttpStatus.BAD_REQUEST
                );
            }

            existing.setRecStatusCode(RecordStatus.DELETED.getCode());
            auditHelper.setChangedFields(existing);
            feeTypeRepository.save(existing);

            return apiResponseHelper.buildSuccess(
                    "FEE_TYPE_DELETED",
                    "Fee type deleted successfully",
                    Collections.emptyList()
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "DELETE_FEE_TYPE_ERROR",
                    "Error deleting fee type",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
