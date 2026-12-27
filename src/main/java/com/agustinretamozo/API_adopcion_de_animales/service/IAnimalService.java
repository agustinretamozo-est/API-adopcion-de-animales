package com.agustinretamozo.API_adopcion_de_animales.service;

import java.util.List;

import com.agustinretamozo.API_adopcion_de_animales.dto.AnimalRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AnimalResponseDTO;

public interface IAnimalService {
    List<AnimalResponseDTO> traerAnimales();

    AnimalResponseDTO crearAnimal(AnimalRequestDTO animalDto);
}
