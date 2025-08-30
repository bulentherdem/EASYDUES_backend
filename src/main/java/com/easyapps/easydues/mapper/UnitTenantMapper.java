package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.UnitTenantDTO;
import com.easyapps.easydues.model.UnitTenant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UnitTenantMapper {

    // Entity -> DTO
    UnitTenantDTO toDTO(UnitTenant entity);

    // DTO -> Entity (yeni entity oluşturma)
    @Mapping(target = "unit", ignore = true) // DTO'da unit yok, burayı set etmiyoruz
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "changedAt", ignore = true)
    @Mapping(target = "changedBy", ignore = true)
    UnitTenant toEntity(UnitTenantDTO dto);

    // Var olan entity'yi DTO verisiyle güncelle (merge)
    @Mapping(target = "unit", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "changedAt", ignore = true)
    @Mapping(target = "changedBy", ignore = true)
    void updateEntityFromDTO(UnitTenantDTO dto, @MappingTarget UnitTenant entity);
}
