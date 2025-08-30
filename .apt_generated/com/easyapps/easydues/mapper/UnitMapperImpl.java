package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.UnitDTO;
import com.easyapps.easydues.dto.UnitOwnerDTO;
import com.easyapps.easydues.dto.UnitTenantDTO;
import com.easyapps.easydues.model.Unit;
import com.easyapps.easydues.model.UnitOwner;
import com.easyapps.easydues.model.UnitTenant;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-30T21:27:57+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20220802-0458, environment: Java 19 (Oracle Corporation)"
)
@Component
public class UnitMapperImpl implements UnitMapper {

    @Autowired
    private UnitOwnerMapper unitOwnerMapper;
    @Autowired
    private UnitTenantMapper unitTenantMapper;

    @Override
    public UnitDTO toDTO(Unit entity) {
        if ( entity == null ) {
            return null;
        }

        UnitDTO unitDTO = new UnitDTO();

        unitDTO.setId( entity.getId() );
        unitDTO.setOwners( unitOwnerSetToUnitOwnerDTOSet( entity.getOwners() ) );
        unitDTO.setRecStatusCode( entity.getRecStatusCode() );
        unitDTO.setTenants( unitTenantSetToUnitTenantDTOSet( entity.getTenants() ) );
        unitDTO.setTotalDebt( entity.getTotalDebt() );
        unitDTO.setTotalPayment( entity.getTotalPayment() );
        unitDTO.setUnitNumber( entity.getUnitNumber() );

        return unitDTO;
    }

    @Override
    public Unit toEntity(UnitDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Unit unit = new Unit();

        unit.setId( dto.getId() );
        unit.setOwners( unitOwnerDTOSetToUnitOwnerSet( dto.getOwners() ) );
        unit.setRecStatusCode( (byte) dto.getRecStatusCode() );
        unit.setTenants( unitTenantDTOSetToUnitTenantSet( dto.getTenants() ) );
        unit.setTotalDebt( dto.getTotalDebt() );
        unit.setTotalPayment( dto.getTotalPayment() );
        unit.setUnitNumber( dto.getUnitNumber() );

        return unit;
    }

    @Override
    public void updateEntityFromDTO(UnitDTO dto, Unit entity) {
        if ( dto == null ) {
            return;
        }

        entity.setId( dto.getId() );
        if ( entity.getOwners() != null ) {
            Set<UnitOwner> set = unitOwnerDTOSetToUnitOwnerSet( dto.getOwners() );
            if ( set != null ) {
                entity.getOwners().clear();
                entity.getOwners().addAll( set );
            }
            else {
                entity.setOwners( null );
            }
        }
        else {
            Set<UnitOwner> set = unitOwnerDTOSetToUnitOwnerSet( dto.getOwners() );
            if ( set != null ) {
                entity.setOwners( set );
            }
        }
        entity.setRecStatusCode( (byte) dto.getRecStatusCode() );
        if ( entity.getTenants() != null ) {
            Set<UnitTenant> set1 = unitTenantDTOSetToUnitTenantSet( dto.getTenants() );
            if ( set1 != null ) {
                entity.getTenants().clear();
                entity.getTenants().addAll( set1 );
            }
            else {
                entity.setTenants( null );
            }
        }
        else {
            Set<UnitTenant> set1 = unitTenantDTOSetToUnitTenantSet( dto.getTenants() );
            if ( set1 != null ) {
                entity.setTenants( set1 );
            }
        }
        entity.setTotalDebt( dto.getTotalDebt() );
        entity.setTotalPayment( dto.getTotalPayment() );
        entity.setUnitNumber( dto.getUnitNumber() );
    }

    protected Set<UnitOwnerDTO> unitOwnerSetToUnitOwnerDTOSet(Set<UnitOwner> set) {
        if ( set == null ) {
            return null;
        }

        Set<UnitOwnerDTO> set1 = new LinkedHashSet<UnitOwnerDTO>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( UnitOwner unitOwner : set ) {
            set1.add( unitOwnerMapper.toDTO( unitOwner ) );
        }

        return set1;
    }

    protected Set<UnitTenantDTO> unitTenantSetToUnitTenantDTOSet(Set<UnitTenant> set) {
        if ( set == null ) {
            return null;
        }

        Set<UnitTenantDTO> set1 = new LinkedHashSet<UnitTenantDTO>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( UnitTenant unitTenant : set ) {
            set1.add( unitTenantMapper.toDTO( unitTenant ) );
        }

        return set1;
    }

    protected Set<UnitOwner> unitOwnerDTOSetToUnitOwnerSet(Set<UnitOwnerDTO> set) {
        if ( set == null ) {
            return null;
        }

        Set<UnitOwner> set1 = new LinkedHashSet<UnitOwner>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( UnitOwnerDTO unitOwnerDTO : set ) {
            set1.add( unitOwnerMapper.toEntity( unitOwnerDTO ) );
        }

        return set1;
    }

    protected Set<UnitTenant> unitTenantDTOSetToUnitTenantSet(Set<UnitTenantDTO> set) {
        if ( set == null ) {
            return null;
        }

        Set<UnitTenant> set1 = new LinkedHashSet<UnitTenant>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( UnitTenantDTO unitTenantDTO : set ) {
            set1.add( unitTenantMapper.toEntity( unitTenantDTO ) );
        }

        return set1;
    }
}
