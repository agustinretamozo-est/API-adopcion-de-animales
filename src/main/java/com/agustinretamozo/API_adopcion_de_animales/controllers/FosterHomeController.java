package com.agustinretamozo.API_adopcion_de_animales.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agustinretamozo.API_adopcion_de_animales.dto.FosterHomeRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.FosterHomeResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.service.FosterHomeService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/forests")
public class FosterHomeController {
    private final FosterHomeService fosterHomeService;

    public FosterHomeController(FosterHomeService fosterHomeService) {
        this.fosterHomeService = fosterHomeService;
    }

    public List<FosterHomeResponseDTO> listarHogares() {
        return fosterHomeService.traerHogares();
    }

    @PostMapping()
    public ResponseEntity<FosterHomeResponseDTO> crearHogar(@RequestBody FosterHomeRequestDTO hogarDto) {
        FosterHomeResponseDTO hogar = fosterHomeService.cargarHogarNuevo(hogarDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(hogar);
    }

}
