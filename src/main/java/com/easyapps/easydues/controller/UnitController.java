package com.easyapps.easydues.controller;

import com.easyapps.easydues.dto.*;
import com.easyapps.easydues.service.*;
import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager")
@RequiredArgsConstructor
public class UnitController {

    private final UnitService unitService;
    private final UnitOwnerService ownerService;
    private final UnitTenantService tenantService;

    /** Apartmana ait tüm daireleri getir */
    @GetMapping("/apartments/{apartmentId}/units")
    public ResponseEntity<ApiResponseDTO> getUnitsByApartment(@PathVariable Long apartmentId) {
    	ApiResponseDTO responseDto = unitService.getUnitsByApartmentId(apartmentId);
       
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }
    
    /** Apartmana yeni daire ekle */
    @PostMapping("/apartments/{apartmentId}/units")
    public ResponseEntity<ApiResponseDTO> addUnitToApartment(@PathVariable Long apartmentId, @RequestBody UnitDTO dto) {
    	ApiResponseDTO responseDto = unitService.addUnitToApartment(apartmentId, dto);
        
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Daire detaylarını getir */
    @GetMapping("/units/{id}")
    public ResponseEntity<ApiResponseDTO> getUnit(@PathVariable Long id) {
    	ApiResponseDTO responseDto = unitService.getUnitWithDetails(id);
        
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Daireyi güncelle */
    @PutMapping("/units/{id}")
    public ResponseEntity<ApiResponseDTO> updateUnit(@PathVariable Long id, @RequestBody UnitDTO dto) {
    	ApiResponseDTO responseDto = unitService.updateUnit(id, dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Daireyi sil */
    @DeleteMapping("/units/{id}")
    public ResponseEntity<ApiResponseDTO> deleteUnit(@PathVariable Long id) {
    	ApiResponseDTO responseDto = unitService.deleteUnit(id);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Sahip işlemleri */
    @PostMapping("/units/{unitId}/owners")
    public ResponseEntity<ApiResponseDTO> addOwner(@PathVariable Long unitId, @RequestBody UnitOwnerDTO dto) {
    	ApiResponseDTO responseDto = ownerService.addOwnerToUnit(unitId, dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    @PutMapping("/owners/{ownerId}")
    public ResponseEntity<ApiResponseDTO> updateOwner(@PathVariable Long ownerId, @RequestBody UnitOwnerDTO dto) {
    	ApiResponseDTO responseDto = ownerService.updateOwner(ownerId, dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    @DeleteMapping("/owners/{ownerId}")
    public ResponseEntity<ApiResponseDTO> deleteOwner(@PathVariable Long ownerId) {
    	ApiResponseDTO responseDto = ownerService.deleteOwner(ownerId);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Kiracı işlemleri */
    @PostMapping("/units/{unitId}/tenants")
    public ResponseEntity<ApiResponseDTO> addTenant(@PathVariable Long unitId, @RequestBody UnitTenantDTO dto) {
    	ApiResponseDTO responseDto = tenantService.addTenantToUnit(unitId, dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    @PutMapping("/tenants/{tenantId}")
    public ResponseEntity<ApiResponseDTO> updateTenant(@PathVariable Long tenantId, @RequestBody UnitTenantDTO dto) {
        ApiResponseDTO responseDto =  tenantService.updateTenant(tenantId, dto);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    @DeleteMapping("/tenants/{tenantId}")
    public ResponseEntity<ApiResponseDTO> deleteTenant(@PathVariable Long tenantId) {
    	ApiResponseDTO responseDto = tenantService.deleteTenant(tenantId);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

}
