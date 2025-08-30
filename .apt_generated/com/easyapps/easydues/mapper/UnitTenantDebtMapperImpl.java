package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.BulkDebtDTO;
import com.easyapps.easydues.model.BulkDebt;
import com.easyapps.easydues.model.UnitTenantDebt;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-30T21:27:57+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20220802-0458, environment: Java 19 (Oracle Corporation)"
)
@Component
public class UnitTenantDebtMapperImpl implements UnitTenantDebtMapper {

    @Override
    public UnitTenantDebt toEntity(BulkDebtDTO dto) {
        if ( dto == null ) {
            return null;
        }

        UnitTenantDebt unitTenantDebt = new UnitTenantDebt();

        unitTenantDebt.setBulkDebt( bulkDebtDTOToBulkDebt( dto ) );
        if ( dto.getAmount() != null ) {
            unitTenantDebt.setAmount( dto.getAmount().longValue() );
        }
        unitTenantDebt.setYear( dto.getYear() );
        unitTenantDebt.setMonth( dto.getMonth() );
        if ( dto.getRecStatusCode() != null ) {
            unitTenantDebt.setRecStatusCode( dto.getRecStatusCode() );
        }

        return unitTenantDebt;
    }

    protected BulkDebt bulkDebtDTOToBulkDebt(BulkDebtDTO bulkDebtDTO) {
        if ( bulkDebtDTO == null ) {
            return null;
        }

        BulkDebt bulkDebt = new BulkDebt();

        bulkDebt.setId( bulkDebtDTO.getBulkDebtId() );

        return bulkDebt;
    }
}
