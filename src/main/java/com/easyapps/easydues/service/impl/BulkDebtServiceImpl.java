package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.BulkDebtDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.mapper.BulkDebtMapper;
import com.easyapps.easydues.mapper.UnitOwnerDebtMapper;
import com.easyapps.easydues.mapper.UnitTenantDebtMapper;
import com.easyapps.easydues.model.*;
import com.easyapps.easydues.model.enums.ApartmentOccupantType;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.*;
import com.easyapps.easydues.service.BulkDebtService;
import com.easyapps.easydues.service.ServiceAuditHelper;
import com.easyapps.easydues.util.ApiResponseHelper;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BulkDebtServiceImpl implements BulkDebtService {

    private final UnitOwnerRepository unitOwnerRepository;
    private final UnitTenantRepository unitTenantRepository;
    private final UnitOwnerDebtRepository unitOwnerDebtRepository;
    private final UnitTenantDebtRepository unitTenantDebtRepository;
    private final FeeTypeRepository feeTypeRepository;
    private final UserRepository userRepository;
    private final BulkDebtRepository bulkDebtRepository;
    private final ApartmentRepository apartmentRepository;
    private final ServiceAuditHelper auditHelper;
    private final ApiResponseHelper apiResponseHelper;
    private final BulkDebtRepository repo;
    private final BulkDebtMapper mapper;

    @Override
    @Transactional
    public ApiResponseDTO createBulkDebtAndRespond(BulkDebtDTO dto) {
        try {
            FeeType feeType = feeTypeRepository.findById(dto.getFeeTypeId())
                    .orElseThrow(() -> new ApiRequestException(
                            "FEE_TYPE_NOT_FOUND",
                            "Fee type not found",
                            HttpStatus.BAD_REQUEST
                    ));

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User manager = null;

            if (auth != null && auth.getPrincipal() instanceof org.springframework.security.core.userdetails.User principal) {
                String email = principal.getUsername();
                manager = userRepository.findByEmail(email)
                        .orElseThrow(() -> new ApiRequestException(
                                "USER_NOT_FOUND",
                                "User not found",
                                HttpStatus.BAD_REQUEST
                        ));
            }

            Apartment apartment = apartmentRepository.findById(dto.getApartmentId())
                    .orElseThrow(() -> new ApiRequestException(
                            "APARTMENT_NOT_FOUND",
                            "Apartment not found",
                            HttpStatus.BAD_REQUEST
                    ));

            BulkDebt bulkDebt = new BulkDebt();
            bulkDebt.setApartment(apartment);
            bulkDebt.setFeeType(feeType);
            bulkDebt.setManager(manager);
            bulkDebt.setAmount(dto.getAmount());
            bulkDebt.setCurrency(dto.getCurrency());
            bulkDebt.setYear(dto.getYear());
            bulkDebt.setMonth(dto.getMonth());
            bulkDebt.setRecStatusCode(RecordStatus.ACTIVE.getCode());

            if (dto.getUnitNumbers() != null && !dto.getUnitNumbers().isEmpty()) {
                String unitsString = dto.getUnitNumbers().stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(","));
                bulkDebt.setUnitNumbers(unitsString);
            }

            BulkDebt savedBulkDebt = bulkDebtRepository.save(bulkDebt);

            // OWNER debts
            if (feeType.getOccupantType() == ApartmentOccupantType.OWNER) {
                if (dto.getUnitNumbers() == null || dto.getUnitNumbers().isEmpty()) {
                    throw new ApiRequestException(
                            "UNIT_NUMBERS_REQUIRED",
                            "Please select the units to assign the debt",
                            HttpStatus.BAD_REQUEST
                    );
                }

                List<UnitOwner> owners = unitOwnerRepository
                        .findByUnitApartmentIdAndUnit_UnitNumberIn(dto.getApartmentId(), dto.getUnitNumbers());

                if (owners.isEmpty()) {
                    throw new ApiRequestException(
                            "OWNERS_NOT_FOUND",
                            "No owners found for the selected units",
                            HttpStatus.BAD_REQUEST
                    );
                }

                List<UnitOwnerDebt> debts = owners.stream().map(owner -> {
                    UnitOwnerDebt debt = UnitOwnerDebtMapper.INSTANCE.toEntity(dto);
                    debt.setUnitOwner(owner);
                    debt.setFeeType(feeType);
                    debt.setBulkDebt(savedBulkDebt);
                    debt.setRecStatusCode(RecordStatus.ACTIVE.getCode());
                    return debt;
                }).toList();

                unitOwnerDebtRepository.saveAll(debts);

            } else { // TENANT debts
                if (dto.getUnitNumbers() == null || dto.getUnitNumbers().isEmpty()) {
                    throw new ApiRequestException(
                            "UNIT_NUMBERS_REQUIRED",
                            "Please select the units to assign the debt",
                            HttpStatus.BAD_REQUEST
                    );
                }

                List<UnitTenant> tenants = unitTenantRepository
                        .findByUnitApartmentIdAndUnit_UnitNumberIn(dto.getApartmentId(), dto.getUnitNumbers());

                if (tenants.isEmpty()) {
                    throw new ApiRequestException(
                            "TENANTS_NOT_FOUND",
                            "No tenants found for the selected units",
                            HttpStatus.BAD_REQUEST
                    );
                }

                List<UnitTenantDebt> debts = tenants.stream().map(tenant -> {
                    UnitTenantDebt debt = UnitTenantDebtMapper.INSTANCE.toEntity(dto);
                    debt.setUnitTenant(tenant);
                    debt.setFeeType(feeType);
                    debt.setBulkDebt(savedBulkDebt);
                    debt.setRecStatusCode(RecordStatus.ACTIVE.getCode());
                    return debt;
                }).toList();

                unitTenantDebtRepository.saveAll(debts);
            }

            return apiResponseHelper.buildSuccess(
                    "BULK_DEBT_CREATED",
                    "Bulk debt has been successfully created",
                    Collections.singletonList(savedBulkDebt.getId()) // tekil değer listeye sarıldı
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "BULK_DEBT_CREATION_FAILED",
                    "Failed to create bulk debt. Please try again later",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional
    public ApiResponseDTO deleteBulkDebtAndRespond(Long bulkDebtId) {
        try {
            BulkDebt debt = repo.findById(bulkDebtId)
                    .orElseThrow(() -> new ApiRequestException(
                            "BULK_DEBT_NOT_FOUND",
                            "Bulk debt not found with id: " + bulkDebtId,
                            HttpStatus.NOT_FOUND
                    ));

            debt.setRecStatusCode((byte) 3); // Mantıksal silme
            auditHelper.setChangedFields(debt);
            repo.save(debt);

            return apiResponseHelper.buildSuccess(
                    "BULK_DEBT_DELETED",
                    "Bulk debt deleted successfully",
                    Collections.singletonList(bulkDebtId)
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "BULK_DEBT_DELETE_FAILED",
                    "Failed to delete bulk debt. Please try again later",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponseDTO getFilteredDebts(Integer year, Integer month, Long feeTypeId, Long apartmentId) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !(auth.getPrincipal() instanceof org.springframework.security.core.userdetails.User principal)) {
                throw new RuntimeException("Kullanıcı oturumu bulunamadı!");
            }

            User manager = userRepository.findByEmail(principal.getUsername())
                    .orElseThrow(() -> new RuntimeException("Manager bulunamadı"));

            Specification<BulkDebt> spec = Specification.where(managerEquals(manager.getId()));

            if (year != null) spec = spec.and(yearEquals(year));
            if (month != null) spec = spec.and(monthEquals(month));
            if (feeTypeId != null) spec = spec.and(feeTypeEquals(feeTypeId));
            if (apartmentId != null) spec = spec.and(apartmentEquals(apartmentId));

            List<BulkDebt> debts = repo.findAll(spec, Sort.by(Sort.Direction.DESC, "createdAt"));

            List<BulkDebtDTO> dtoList = debts.stream()
                    .map(b -> {
                        BulkDebtDTO dto = mapper.toDTO(b);
                        if (b.getApartment() != null) {
                            dto.setApartmentName(b.getApartment().getName());
                        }
                        if (b.getFeeType() != null) {
                            dto.setFeeTypeName(b.getFeeType().getName());
                        }
                        return dto;
                    })
                    .toList();

            // data her zaman List<Object>
            List<Object> data = dtoList.isEmpty() 
                    ? Collections.emptyList() 
                    : dtoList.stream().map(d -> (Object) d).toList();

            return apiResponseHelper.buildSuccess(
                    "FILTERED_DEBTS_RETRIEVED",
                    "Filtered debts retrieved successfully",
                    data
            );

        } catch (Exception ex) {
            throw new ApiRequestException(
                    "GET_FILTERED_DEBTS_ERROR",
                    "Error retrieving filtered debts",
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // ---- Specification Helpers ----
    private Specification<BulkDebt> managerEquals(Long managerId) {
        return (root, query, cb) -> cb.equal(root.get("manager").get("id"), managerId);
    }

    private Specification<BulkDebt> yearEquals(Integer year) {
        return (root, query, cb) -> cb.equal(root.get("year"), year);
    }

    private Specification<BulkDebt> monthEquals(Integer month) {
        return (root, query, cb) -> cb.equal(root.get("month"), month);
    }

    private Specification<BulkDebt> feeTypeEquals(Long feeTypeId) {
        return (root, query, cb) -> cb.equal(root.get("feeType").get("id"), feeTypeId);
    }

    private Specification<BulkDebt> apartmentEquals(Long apartmentId) {
        return (root, query, cb) -> cb.equal(root.get("apartment").get("id"), apartmentId);
    }

	@Override
	public ApiResponseDTO createBulkDebt(BulkDebtDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ApiResponseDTO deleteBulkDebt(Long id) {
		// TODO Auto-generated method stub
		return null;
	}


}
