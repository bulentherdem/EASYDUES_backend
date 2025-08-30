package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.BulkDebtDTO;
import com.easyapps.easydues.model.UnitOwnerDebt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UnitOwnerDebtMapper {

    UnitOwnerDebtMapper INSTANCE = Mappers.getMapper(UnitOwnerDebtMapper.class);

    @Mapping(source = "amount", target = "amount")
    @Mapping(source = "year", target = "year")
    @Mapping(source = "month", target = "month")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "unitOwner", ignore = true)
    @Mapping(target = "feeType", ignore = true)
    @Mapping(target = "changedAt", ignore = true)
    @Mapping(target = "changedBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(source = "bulkDebtId", target = "bulkDebt.id")
    UnitOwnerDebt toEntity(BulkDebtDTO dto);
}
