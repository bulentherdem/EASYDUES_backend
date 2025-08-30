package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.BulkDebtDTO;
import com.easyapps.easydues.model.Apartment;
import com.easyapps.easydues.model.BulkDebt;
import com.easyapps.easydues.model.FeeType;
import com.easyapps.easydues.model.User;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-30T21:27:57+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20220802-0458, environment: Java 19 (Oracle Corporation)"
)
@Component
public class BulkDebtMapperImpl implements BulkDebtMapper {

    @Override
    public BulkDebtDTO toDTO(BulkDebt entity) {
        if ( entity == null ) {
            return null;
        }

        BulkDebtDTO bulkDebtDTO = new BulkDebtDTO();

        bulkDebtDTO.setBulkDebtId( entity.getId() );
        bulkDebtDTO.setApartmentId( entityApartmentId( entity ) );
        bulkDebtDTO.setApartmentName( entityApartmentName( entity ) );
        bulkDebtDTO.setFeeTypeId( entityFeeTypeId( entity ) );
        bulkDebtDTO.setFeeTypeName( entityFeeTypeName( entity ) );
        bulkDebtDTO.setAmount( entity.getAmount() );
        bulkDebtDTO.setCurrency( entity.getCurrency() );
        bulkDebtDTO.setYear( entity.getYear() );
        bulkDebtDTO.setMonth( entity.getMonth() );
        bulkDebtDTO.setManagerId( entityManagerId( entity ) );
        bulkDebtDTO.setRecStatusCode( entity.getRecStatusCode() );

        bulkDebtDTO.setUnitNumbers( convertStringToList(entity.getUnitNumbers()) );

        return bulkDebtDTO;
    }

    @Override
    public BulkDebt toEntity(BulkDebtDTO dto) {
        if ( dto == null ) {
            return null;
        }

        BulkDebt bulkDebt = new BulkDebt();

        bulkDebt.setAmount( dto.getAmount() );
        bulkDebt.setCurrency( dto.getCurrency() );
        bulkDebt.setMonth( dto.getMonth() );
        bulkDebt.setYear( dto.getYear() );

        bulkDebt.setUnitNumbers( convertListToString(dto.getUnitNumbers()) );

        return bulkDebt;
    }

    private Long entityApartmentId(BulkDebt bulkDebt) {
        if ( bulkDebt == null ) {
            return null;
        }
        Apartment apartment = bulkDebt.getApartment();
        if ( apartment == null ) {
            return null;
        }
        Long id = apartment.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityApartmentName(BulkDebt bulkDebt) {
        if ( bulkDebt == null ) {
            return null;
        }
        Apartment apartment = bulkDebt.getApartment();
        if ( apartment == null ) {
            return null;
        }
        String name = apartment.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityFeeTypeId(BulkDebt bulkDebt) {
        if ( bulkDebt == null ) {
            return null;
        }
        FeeType feeType = bulkDebt.getFeeType();
        if ( feeType == null ) {
            return null;
        }
        Long id = feeType.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityFeeTypeName(BulkDebt bulkDebt) {
        if ( bulkDebt == null ) {
            return null;
        }
        FeeType feeType = bulkDebt.getFeeType();
        if ( feeType == null ) {
            return null;
        }
        String name = feeType.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityManagerId(BulkDebt bulkDebt) {
        if ( bulkDebt == null ) {
            return null;
        }
        User manager = bulkDebt.getManager();
        if ( manager == null ) {
            return null;
        }
        Long id = manager.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
