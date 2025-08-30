package com.easyapps.easydues.controller;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.FeeTypeDTO;
import com.easyapps.easydues.service.FeeTypeService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager/fee-types")
@RequiredArgsConstructor
public class FeeTypeController {

    private final FeeTypeService feeTypeService;

    /** Tüm aktif aidat tiplerini listele */
    @GetMapping
    public ResponseEntity<ApiResponseDTO> getFeeTypes() {
    	ApiResponseDTO responseDto = feeTypeService.getActiveFeeTypes();
 
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
   }

    /** Yeni aidat tipi ekle */
    @PostMapping
    public ResponseEntity<ApiResponseDTO> createFeeType(@RequestBody FeeTypeDTO dto) {
    	ApiResponseDTO responseDto = feeTypeService.addFeeType(dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
     }

    /** Tek aidat tipini getir */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> getFeeType(@PathVariable Long id) {
    	ApiResponseDTO responseDto = feeTypeService.getFeeTypeById(id);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
     }

    /** Aidat tipini güncelle */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> updateFeeType(@PathVariable Long id, @RequestBody FeeTypeDTO dto) {
    	ApiResponseDTO responseDto =  feeTypeService.updateFeeType(id, dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
     }

    /** Aidat tipini sil */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> deleteFeeType(@PathVariable Long id) {
    	ApiResponseDTO responseDto = feeTypeService.deleteFeeType(id);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
     }
}
