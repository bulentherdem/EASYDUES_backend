package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.AnnouncementDTO;
import com.easyapps.easydues.model.Announcement;
import com.easyapps.easydues.model.enums.AnnouncementStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AnnouncementMapper {

    AnnouncementMapper INSTANCE = Mappers.getMapper(AnnouncementMapper.class);

    @Mappings({
        @Mapping(source = "manager.id", target = "managerId"),
        @Mapping(source = "apartment.id", target = "apartmentId"),
        @Mapping(source = "apartment.name", target = "apartmentName"), // apartmentName eklendi
        @Mapping(source = "status", target = "status", qualifiedByName = "statusToByte"),
        @Mapping(source = "title", target = "title"),
        @Mapping(source = "content", target = "content"),
        @Mapping(source = "announcementDate", target = "announcementDate")
    })
    AnnouncementDTO toDTO(Announcement announcement);

    @Mappings({
        @Mapping(source = "status", target = "status", qualifiedByName = "byteToStatus"),

        @Mapping(target = "manager", ignore = true), // Service katmanında DTO’daki managerId ile set edilecek
        @Mapping(target = "apartment", ignore = true), // Service katmanında DTO’daki apartmentId ile set edilecek
        @Mapping(target = "id", ignore = true),
        @Mapping(target = "createdAt", ignore = true),
        @Mapping(target = "createdBy", ignore = true),
        @Mapping(target = "changedAt", ignore = true),
        @Mapping(target = "changedBy", ignore = true),
    })
    Announcement toEntity(AnnouncementDTO dto);

    // Enum -> byte dönüşümü
    @Named("statusToByte")
    default byte statusToByte(AnnouncementStatus status) {
        return status != null ? status.getCode() : 0;
    }

    // Byte -> Enum dönüşümü
    @Named("byteToStatus")
    default AnnouncementStatus byteToStatus(byte code) {
        return AnnouncementStatus.fromCode(code);
    }
}
