package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.UnitTenantDTO;
import com.easyapps.easydues.model.UnitTenant;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-30T21:27:58+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20220802-0458, environment: Java 19 (Oracle Corporation)"
)
@Component
public class UnitTenantMapperImpl implements UnitTenantMapper {

    @Override
    public UnitTenantDTO toDTO(UnitTenant entity) {
        if ( entity == null ) {
            return null;
        }

        UnitTenantDTO unitTenantDTO = new UnitTenantDTO();

        unitTenantDTO.setEmail( entity.getEmail() );
        unitTenantDTO.setFullName( entity.getFullName() );
        unitTenantDTO.setId( entity.getId() );
        unitTenantDTO.setMoveInDate( entity.getMoveInDate() );

        return unitTenantDTO;
    }

    @Override
    public UnitTenant toEntity(UnitTenantDTO dto) {
        if ( dto == null ) {
            return null;
        }

        UnitTenant unitTenant = new UnitTenant();

        unitTenant.setEmail( dto.getEmail() );
        unitTenant.setFullName( dto.getFullName() );
        unitTenant.setId( dto.getId() );
        unitTenant.setMoveInDate( dto.getMoveInDate() );

        return unitTenant;
    }

    @Override
    public void updateEntityFromDTO(UnitTenantDTO dto, UnitTenant entity) {
        if ( dto == null ) {
            return;
        }

        entity.setEmail( dto.getEmail() );
        entity.setFullName( dto.getFullName() );
        entity.setId( dto.getId() );
        entity.setMoveInDate( dto.getMoveInDate() );
    }
}
