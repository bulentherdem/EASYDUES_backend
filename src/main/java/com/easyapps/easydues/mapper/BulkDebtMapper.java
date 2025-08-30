package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.BulkDebtDTO;
import com.easyapps.easydues.model.BulkDebt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface BulkDebtMapper {

    BulkDebtMapper INSTANCE = Mappers.getMapper(BulkDebtMapper.class);

    @Mappings({
        @Mapping(source = "id", target = "bulkDebtId"),
        @Mapping(source = "apartment.id", target = "apartmentId"),
        @Mapping(source = "apartment.name", target = "apartmentName"), 
        @Mapping(source = "feeType.id", target = "feeTypeId"),
        @Mapping(source = "feeType.name", target = "feeTypeName"),
        @Mapping(source = "amount", target = "amount"),
        @Mapping(source = "currency", target = "currency"),
        @Mapping(source = "year", target = "year"),
        @Mapping(source = "month", target = "month"),
        @Mapping(source = "manager.id", target = "managerId"),
        @Mapping(source = "recStatusCode", target = "recStatusCode"),
        @Mapping(target = "unitNumbers", expression = "java(convertStringToList(entity.getUnitNumbers()))")
    })
    BulkDebtDTO toDTO(BulkDebt entity);

    @Mappings({
        @Mapping(target = "apartment", ignore = true),
        @Mapping(target = "feeType", ignore = true),
        @Mapping(target = "manager", ignore = true),
        @Mapping(target = "id", ignore = true),
        @Mapping(target = "createdAt", ignore = true),
        @Mapping(target = "createdBy", ignore = true),
        @Mapping(target = "changedAt", ignore = true),
        @Mapping(target = "changedBy", ignore = true),
        @Mapping(target = "recStatusCode", ignore = true),
        @Mapping(target = "ownerDebts", ignore = true),
        @Mapping(target = "tenantDebts", ignore = true),
        @Mapping(target = "unitNumbers", expression = "java(convertListToString(dto.getUnitNumbers()))")
    })
    BulkDebt toEntity(BulkDebtDTO dto);

    // Helper metodlar
    default List<Integer> convertStringToList(String unitNumbers) {
        if (unitNumbers == null || unitNumbers.isEmpty()) return null;
        return Arrays.stream(unitNumbers.split(","))
                     .map(Integer::parseInt)
                     .collect(Collectors.toList());
    }

    default String convertListToString(List<Integer> unitNumbers) {
        if (unitNumbers == null || unitNumbers.isEmpty()) return null;
        return unitNumbers.stream()
                          .map(String::valueOf)
                          .collect(Collectors.joining(","));
    }
}




