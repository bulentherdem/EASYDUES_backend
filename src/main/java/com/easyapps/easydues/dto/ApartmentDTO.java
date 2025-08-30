package com.easyapps.easydues.dto;

import java.math.BigDecimal;
import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ApartmentDTO {

    private Long id;                
    private Long managerId;                
    private int recStatusCode;
    private String name;
    private String blockName;       
    private String address;        
    private String countryCode;
    private String currency;
    private int numberOfUnits;
    private BigDecimal totalDuesAmount; 
    
    private Instant createdAt;
    private String createdBy;
    private Instant changedAt;
    private String changedBy;
}