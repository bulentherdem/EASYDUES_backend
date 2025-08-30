package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.UnitOwnerDTO;
import com.easyapps.easydues.model.UnitOwner;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UnitOwnerMapper {

    @Mappings({
        @Mapping(target = "id", ignore = false),
        @Mapping(target = "fullName", ignore = false),
        @Mapping(target = "email", ignore = false),
        @Mapping(target = "moveInDate", ignore = false),
    })
    UnitOwnerDTO toDTO(UnitOwner entity);

    @Mappings({
        @Mapping(target = "id", ignore = false),
        @Mapping(target = "fullName", ignore = false),
        @Mapping(target = "email", ignore = false),
        @Mapping(target = "moveInDate", ignore = false),

        // DTO'da olmadığı için unit alanını set etmiyoruz
        @Mapping(target = "unit", ignore = true),

        // BaseEntity alanlarını ignore et
        @Mapping(target = "createdAt", ignore = true),
        @Mapping(target = "createdBy", ignore = true),
        @Mapping(target = "changedAt", ignore = true),
        @Mapping(target = "changedBy", ignore = true),
    })
    UnitOwner toEntity(UnitOwnerDTO dto);
}
