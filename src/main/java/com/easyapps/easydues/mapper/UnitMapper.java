package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.UnitDTO;
import com.easyapps.easydues.model.Unit;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    uses = {UnitOwnerMapper.class, UnitTenantMapper.class},
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UnitMapper {

    // Entity → DTO
    UnitDTO toDTO(Unit entity);

    // DTO → Entity
    Unit toEntity(UnitDTO dto);

    void updateEntityFromDTO(UnitDTO dto, @MappingTarget Unit entity);
}
