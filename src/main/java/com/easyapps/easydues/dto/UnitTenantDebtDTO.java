package com.easyapps.easydues.dto;

import lombok.Data;

@Data
public class UnitTenantDebtDTO {
    private Long id;
    private Long unitTenantId;
    private Long feeTypeId;
    private Long amount;
    private Integer year;
    private Integer month;
    private Long bulkDebtId;
}
