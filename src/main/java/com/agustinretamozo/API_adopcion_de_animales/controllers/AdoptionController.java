package com.agustinretamozo.API_adopcion_de_animales.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agustinretamozo.API_adopcion_de_animales.dto.AdoptionRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AdoptionResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.service.AdoptionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/adoption-cases")
public class AdoptionController {
    private final AdoptionService adoptionService;

    public AdoptionController(AdoptionService adoptionService) {
        this.adoptionService = adoptionService;
    }

    @PostMapping()
    public ResponseEntity<AdoptionResponseDTO> crearAdopcion(@RequestBody AdoptionRequestDTO adoptionDto) {
        AdoptionResponseDTO adoption = adoptionService.crearSolicitudAdopcion(adoptionDto.animal_id(),
                adoptionDto.adopter_id());
        return ResponseEntity.status(HttpStatus.CREATED).body(adoption);
    }

}
