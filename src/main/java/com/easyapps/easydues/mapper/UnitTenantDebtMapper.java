package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.BulkDebtDTO;
import com.easyapps.easydues.model.UnitTenantDebt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UnitTenantDebtMapper {

    UnitTenantDebtMapper INSTANCE = Mappers.getMapper(UnitTenantDebtMapper.class);

    @Mapping(source = "amount", target = "amount")
    @Mapping(source = "year", target = "year")
    @Mapping(source = "month", target = "month")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "unitTenant", ignore = true)
    @Mapping(target = "feeType", ignore = true)
    @Mapping(target = "changedAt", ignore = true)
    @Mapping(target = "changedBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(source = "bulkDebtId", target = "bulkDebt.id")
    UnitTenantDebt toEntity(BulkDebtDTO dto);
}
