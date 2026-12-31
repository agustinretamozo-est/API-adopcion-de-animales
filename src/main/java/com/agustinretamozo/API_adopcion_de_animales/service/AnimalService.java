package com.agustinretamozo.API_adopcion_de_animales.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import com.agustinretamozo.API_adopcion_de_animales.dto.AnimalRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AnimalResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.mapper.Mapper;
import com.agustinretamozo.API_adopcion_de_animales.model.Animal;
import com.agustinretamozo.API_adopcion_de_animales.repository.AnimalRepository;

import jakarta.transaction.Transactional;

@Transactional
@Service
public class AnimalService implements IAnimalService {
    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @Override
    public List<AnimalResponseDTO> traerAnimales() {
        return animalRepository.findAll().stream().map(Mapper::toDto).toList();
    }

    @Override
    public AnimalResponseDTO crearAnimal(AnimalRequestDTO animalDto) {
        if (animalRepository.existsByNameIgnoreCaseAndSpeciesIgnoreCase(
                animalDto.name(), animalDto.species())) {
            throw new IllegalStateException("El animal ya esta registrado");
        }
        Animal animal = Animal.builder()
                .name(animalDto.name())
                .species(animalDto.species())
                .age(animalDto.age())
                .created_at(LocalDate.now())
                .status("AVAILABLE")
                .build();

        Animal animalGuardado = animalRepository.save(animal);

        // Devuelve un objeto de tipo AnimalResponseDTO
        return Mapper.toDto(animalGuardado);
    }
}
