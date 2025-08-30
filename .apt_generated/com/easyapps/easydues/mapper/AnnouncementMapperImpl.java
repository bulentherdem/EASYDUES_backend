package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.AnnouncementDTO;
import com.easyapps.easydues.model.Announcement;
import com.easyapps.easydues.model.Apartment;
import com.easyapps.easydues.model.User;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-30T21:27:57+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20220802-0458, environment: Java 19 (Oracle Corporation)"
)
@Component
public class AnnouncementMapperImpl implements AnnouncementMapper {

    @Override
    public AnnouncementDTO toDTO(Announcement announcement) {
        if ( announcement == null ) {
            return null;
        }

        AnnouncementDTO announcementDTO = new AnnouncementDTO();

        announcementDTO.setManagerId( announcementManagerId( announcement ) );
        announcementDTO.setApartmentId( announcementApartmentId( announcement ) );
        announcementDTO.setApartmentName( announcementApartmentName( announcement ) );
        if ( announcement.getStatus() != null ) {
            announcementDTO.setStatus( statusToByte( announcement.getStatus() ) );
        }
        announcementDTO.setTitle( announcement.getTitle() );
        announcementDTO.setContent( announcement.getContent() );
        announcementDTO.setAnnouncementDate( announcement.getAnnouncementDate() );
        announcementDTO.setId( announcement.getId() );
        announcementDTO.setRecStatusCode( announcement.getRecStatusCode() );

        return announcementDTO;
    }

    @Override
    public Announcement toEntity(AnnouncementDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Announcement announcement = new Announcement();

        announcement.setStatus( byteToStatus( (byte) dto.getStatus() ) );
        announcement.setAnnouncementDate( dto.getAnnouncementDate() );
        announcement.setContent( dto.getContent() );
        announcement.setRecStatusCode( (byte) dto.getRecStatusCode() );
        announcement.setTitle( dto.getTitle() );

        return announcement;
    }

    private Long announcementManagerId(Announcement announcement) {
        if ( announcement == null ) {
            return null;
        }
        User manager = announcement.getManager();
        if ( manager == null ) {
            return null;
        }
        Long id = manager.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long announcementApartmentId(Announcement announcement) {
        if ( announcement == null ) {
            return null;
        }
        Apartment apartment = announcement.getApartment();
        if ( apartment == null ) {
            return null;
        }
        Long id = apartment.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String announcementApartmentName(Announcement announcement) {
        if ( announcement == null ) {
            return null;
        }
        Apartment apartment = announcement.getApartment();
        if ( apartment == null ) {
            return null;
        }
        String name = apartment.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
