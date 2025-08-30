package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.ApartmentDTO;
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
public class ApartmentMapperImpl implements ApartmentMapper {

    @Override
    public ApartmentDTO toDTO(Apartment apartment) {
        if ( apartment == null ) {
            return null;
        }

        ApartmentDTO apartmentDTO = new ApartmentDTO();

        apartmentDTO.setManagerId( apartmentManagerId( apartment ) );
        apartmentDTO.setAddress( apartment.getAddress() );
        apartmentDTO.setBlockName( apartment.getBlockName() );
        apartmentDTO.setChangedBy( apartment.getChangedBy() );
        apartmentDTO.setCountryCode( apartment.getCountryCode() );
        apartmentDTO.setCreatedAt( apartment.getCreatedAt() );
        apartmentDTO.setCreatedBy( apartment.getCreatedBy() );
        apartmentDTO.setCurrency( apartment.getCurrency() );
        apartmentDTO.setId( apartment.getId() );
        apartmentDTO.setName( apartment.getName() );
        if ( apartment.getNumberOfUnits() != null ) {
            apartmentDTO.setNumberOfUnits( apartment.getNumberOfUnits() );
        }
        apartmentDTO.setRecStatusCode( apartment.getRecStatusCode() );
        apartmentDTO.setTotalDuesAmount( apartment.getTotalDuesAmount() );

        return apartmentDTO;
    }

    @Override
    public Apartment toEntity(ApartmentDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Apartment apartment = new Apartment();

        apartment.setManager( apartmentDTOToUser( dto ) );
        apartment.setCreatedBy( dto.getCreatedBy() );
        apartment.setCreatedAt( dto.getCreatedAt() );
        apartment.setChangedAt( dto.getChangedAt() );
        apartment.setChangedBy( dto.getChangedBy() );
        apartment.setAddress( dto.getAddress() );
        apartment.setBlockName( dto.getBlockName() );
        apartment.setCountryCode( dto.getCountryCode() );
        apartment.setCurrency( dto.getCurrency() );
        apartment.setId( dto.getId() );
        apartment.setName( dto.getName() );
        apartment.setNumberOfUnits( dto.getNumberOfUnits() );
        apartment.setRecStatusCode( (byte) dto.getRecStatusCode() );
        apartment.setTotalDuesAmount( dto.getTotalDuesAmount() );

        return apartment;
    }

    private Long apartmentManagerId(Apartment apartment) {
        if ( apartment == null ) {
            return null;
        }
        User manager = apartment.getManager();
        if ( manager == null ) {
            return null;
        }
        Long id = manager.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected User apartmentDTOToUser(ApartmentDTO apartmentDTO) {
        if ( apartmentDTO == null ) {
            return null;
        }

        User user = new User();

        user.setId( apartmentDTO.getManagerId() );

        return user;
    }
}
