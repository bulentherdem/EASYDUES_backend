package com.easyapps.easydues.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BulkDebtDTO {
    private Long bulkDebtId;        
    private Long apartmentId; 
    private String apartmentName;
    private Long feeTypeId;   
    private String feeTypeName;
    private BigDecimal amount;      
    private String currency;        
    private Integer year;           
    private Integer month;          
    private List<Integer> unitNumbers; 
    private Byte recStatusCode;     
    private Long managerId;         
}