package com.agustinretamozo.API_adopcion_de_animales.controllers;

import com.agustinretamozo.API_adopcion_de_animales.dto.AnimalRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AnimalResponseDTO;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.agustinretamozo.API_adopcion_de_animales.service.IAnimalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/animals")
public class AnimalController {

    private final IAnimalService animalService;

    public AnimalController(IAnimalService animalService) {
        this.animalService = animalService;
    }

    @PostMapping()
    public ResponseEntity<AnimalResponseDTO> registrarAnimal(@Valid @RequestBody AnimalRequestDTO animalDto) {
        AnimalResponseDTO animalCreado = animalService.crearAnimal(animalDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(animalCreado);
    }

    @GetMapping()
    public ResponseEntity<List<AnimalResponseDTO>> listarAnimales() {
        return ResponseEntity.ok(animalService.traerAnimales());
    }

}
