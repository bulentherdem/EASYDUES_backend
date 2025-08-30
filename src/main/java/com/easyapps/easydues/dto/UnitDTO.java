package com.easyapps.easydues.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UnitDTO {
    private Long id;
    private int recStatusCode;
    private Integer unitNumber;
    private BigDecimal totalDebt;
    private BigDecimal totalPayment;
    private Set<UnitOwnerDTO> owners;
    private Set<UnitTenantDTO> tenants;
}
