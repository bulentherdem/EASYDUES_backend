package com.easyapps.easydues.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UnitTenantDTO {
    private Long id;
    private String fullName;
    private String email;
    private LocalDate moveInDate;
}
