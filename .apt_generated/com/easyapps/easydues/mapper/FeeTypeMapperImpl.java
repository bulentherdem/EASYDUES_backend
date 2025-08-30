package com.easyapps.easydues.mapper;

import com.easyapps.easydues.dto.FeeTypeDTO;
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
public class FeeTypeMapperImpl implements FeeTypeMapper {

    @Override
    public FeeTypeDTO toDTO(FeeType feeType) {
        if ( feeType == null ) {
            return null;
        }

        FeeTypeDTO feeTypeDTO = new FeeTypeDTO();

        feeTypeDTO.setManagerId( feeTypeManagerId( feeType ) );
        feeTypeDTO.setDescription( feeType.getDescription() );
        feeTypeDTO.setId( feeType.getId() );
        feeTypeDTO.setName( feeType.getName() );
        feeTypeDTO.setOccupantType( feeType.getOccupantType() );
        feeTypeDTO.setRecStatusCode( feeType.getRecStatusCode() );

        return feeTypeDTO;
    }

    @Override
    public FeeType toEntity(FeeTypeDTO dto) {
        if ( dto == null ) {
            return null;
        }

        FeeType feeType = new FeeType();

        feeType.setDescription( dto.getDescription() );
        feeType.setName( dto.getName() );
        feeType.setOccupantType( dto.getOccupantType() );

        return feeType;
    }

    private Long feeTypeManagerId(FeeType feeType) {
        if ( feeType == null ) {
            return null;
        }
        User manager = feeType.getManager();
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
