package com.easyapps.easydues.controller;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.BulkDebtDTO;
import com.easyapps.easydues.service.BulkDebtService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager/bulk-debts")
@RequiredArgsConstructor
public class BulkDebtController {

    private final BulkDebtService bulkDebtService;

    /** Toplu borç ekle */
    @PostMapping
    public ResponseEntity<ApiResponseDTO> createBulkDebt(@RequestBody BulkDebtDTO dto) {
    	ApiResponseDTO responseDto = bulkDebtService.createBulkDebt(dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Filtreli listele */
    @GetMapping
    public ResponseEntity<ApiResponseDTO> listFiltered(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Long feeTypeId,
            @RequestParam(required = false) Long apartmentId
    ) {
    	ApiResponseDTO responseDto = bulkDebtService.getFilteredDebts(year, month, feeTypeId, apartmentId);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Toplu borç sil */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> deleteBulkDebt(@PathVariable Long id) {
    	ApiResponseDTO responseDto = bulkDebtService.deleteBulkDebt(id);
        
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }
}
