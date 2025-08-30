package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.FeeTypeDTO;
import com.easyapps.easydues.model.FeeType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FeeTypeMapper {

    FeeTypeMapper INSTANCE = Mappers.getMapper(FeeTypeMapper.class);

    @Mapping(source = "manager.id", target = "managerId")
    FeeTypeDTO toDTO(FeeType feeType);

    @Mappings({
        @Mapping(target = "manager", ignore = true), // servis katmanında set edilecek
        @Mapping(target = "id", ignore = true),
        @Mapping(target = "createdAt", ignore = true),
        @Mapping(target = "createdBy", ignore = true),
        @Mapping(target = "changedAt", ignore = true),
        @Mapping(target = "changedBy", ignore = true),
        @Mapping(target = "recStatusCode", ignore = true) 
    })
    FeeType toEntity(FeeTypeDTO dto);
}
