package com.easyapps.easydues.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.easyapps.easydues.dto.ApartmentDTO;
import com.easyapps.easydues.model.Apartment;

@Mapper(componentModel = "spring")
public interface ApartmentMapper {

    ApartmentMapper INSTANCE = Mappers.getMapper(ApartmentMapper.class);

    @Mapping(source = "manager.id", target = "managerId")
    @Mapping(target = "changedAt", ignore = true)
    ApartmentDTO toDTO(Apartment apartment);

    @Mapping(source = "managerId", target = "manager.id")
    Apartment toEntity(ApartmentDTO dto);
}