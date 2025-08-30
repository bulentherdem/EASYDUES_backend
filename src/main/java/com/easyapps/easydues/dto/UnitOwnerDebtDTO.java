package com.easyapps.easydues.dto;

import lombok.Data;

@Data
public class UnitOwnerDebtDTO {
    private Long id;
    private Long unitOwnerId;
    private Long feeTypeId;
    private Long amount;
    private Integer year;
    private Integer month;
    private Long bulkDebtId;
}
