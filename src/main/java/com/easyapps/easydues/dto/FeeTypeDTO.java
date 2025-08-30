package com.easyapps.easydues.dto;

import java.math.BigDecimal;

import com.easyapps.easydues.model.enums.ApartmentOccupantType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class FeeTypeDTO {

    private Long id;                
    private Long managerId;                
    private int recStatusCode;
    private String name;
    private String description;     
    private BigDecimal defaultAmount; 
    private String currency;
    private ApartmentOccupantType occupantType; // OWNER veya TENANT
}
