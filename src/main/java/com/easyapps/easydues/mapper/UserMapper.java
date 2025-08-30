package com.easyapps.easydues.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import com.easyapps.easydues.dto.UserDTO;
import com.easyapps.easydues.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mappings({
        @Mapping(source = "phoneNumber1", target = "primaryPhone"),
        @Mapping(source = "phoneNumber2", target = "secondaryPhone"),
        @Mapping(source = "userType", target = "role"),
        @Mapping(source = "lastLoginAt", target = "loginTime"),

        // Ignore fields that do not exist in DTO or should not be exposed
        @Mapping(target = "token", ignore = true),
    })
    UserDTO toDTO(User user);

    @Mappings({
        @Mapping(source = "primaryPhone", target = "phoneNumber1"),
        @Mapping(source = "secondaryPhone", target = "phoneNumber2"),
        @Mapping(source = "role", target = "userType"),
        @Mapping(source = "loginTime", target = "lastLoginAt"),
        @Mapping(target = "id", ignore = false),
        @Mapping(target = "fullName", ignore = false),
        @Mapping(target = "email", ignore = false),

        // Ignore fields that should not be set from DTO (e.g. password, tokens)
        @Mapping(target = "token", ignore = true),
        @Mapping(target = "password", ignore = true),
        @Mapping(target = "activationToken", ignore = true),
        @Mapping(target = "resetToken", ignore = true),
        @Mapping(target = "resetTokenExpiry", ignore = true),
        @Mapping(target = "recStatusCode", ignore = true),
        @Mapping(target = "changedAt", ignore = true),
        @Mapping(target = "changedBy", ignore = true),
        @Mapping(target = "createdAt", ignore = true),
        @Mapping(target = "createdBy", ignore = true)
        
    })
    User toEntity(UserDTO dto);
}
