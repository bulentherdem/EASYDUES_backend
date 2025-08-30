package com.easyapps.easydues.controller;

import com.easyapps.easydues.dto.ApartmentDTO;
import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.service.ApartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/manager/apartments")
@RequiredArgsConstructor
public class ApartmentController {

    private final ApartmentService apartmentService;

    /** Tüm aktif apartmanları listele */
    @GetMapping
    public ResponseEntity<ApiResponseDTO> getApartments() {
    	ApiResponseDTO responseDto = apartmentService.getActiveApartments(); 

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Yeni apartman ekle */
    @PostMapping
    public ResponseEntity<ApiResponseDTO> createApartment(@RequestBody ApartmentDTO apartmentDTO) {
    	ApiResponseDTO responseDto = apartmentService.addApartment(apartmentDTO);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Tek apartman getir */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> getApartment(@PathVariable Long id) {
    	ApiResponseDTO responseDto = apartmentService.getApartmentById(id);
        
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Apartmanı güncelle */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> updateApartment(@PathVariable Long id,
                                                          @RequestBody ApartmentDTO dto) {
    	ApiResponseDTO responseDto = apartmentService.updateApartment(id, dto);
        
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Apartmanı sil */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> deleteApartment(@PathVariable Long id) {
    	ApiResponseDTO responseDto = apartmentService.deleteApartment(id);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }
}
