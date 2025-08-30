package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.UnitOwnerDTO;
import com.easyapps.easydues.model.UnitOwner;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-30T21:27:58+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20220802-0458, environment: Java 19 (Oracle Corporation)"
)
@Component
public class UnitOwnerMapperImpl implements UnitOwnerMapper {

    @Override
    public UnitOwnerDTO toDTO(UnitOwner entity) {
        if ( entity == null ) {
            return null;
        }

        UnitOwnerDTO unitOwnerDTO = new UnitOwnerDTO();

        unitOwnerDTO.setId( entity.getId() );
        unitOwnerDTO.setFullName( entity.getFullName() );
        unitOwnerDTO.setEmail( entity.getEmail() );
        unitOwnerDTO.setMoveInDate( entity.getMoveInDate() );

        return unitOwnerDTO;
    }

    @Override
    public UnitOwner toEntity(UnitOwnerDTO dto) {
        if ( dto == null ) {
            return null;
        }

        UnitOwner unitOwner = new UnitOwner();

        unitOwner.setId( dto.getId() );
        unitOwner.setFullName( dto.getFullName() );
        unitOwner.setEmail( dto.getEmail() );
        unitOwner.setMoveInDate( dto.getMoveInDate() );

        return unitOwner;
    }
}
