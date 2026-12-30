package com.agustinretamozo.API_adopcion_de_animales.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agustinretamozo.API_adopcion_de_animales.dto.AdopterRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AdopterResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.service.AdopterService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/adopters")
public class AdopterController {

    private final AdopterService adopterService;

    public AdopterController(AdopterService adopterService) {
        this.adopterService = adopterService;
    }

    @PostMapping()
    public ResponseEntity<AdopterResponseDTO> crearAdopter(@RequestBody AdopterRequestDTO adopterDto) {
        AdopterResponseDTO adopter = adopterService.cargarAdopterNuevo(adopterDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(adopter);
    }

}
