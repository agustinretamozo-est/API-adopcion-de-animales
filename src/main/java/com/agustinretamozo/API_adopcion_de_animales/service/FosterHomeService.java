package com.agustinretamozo.API_adopcion_de_animales.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.agustinretamozo.API_adopcion_de_animales.model.Animal;
import com.agustinretamozo.API_adopcion_de_animales.model.FosterHome;
import com.agustinretamozo.API_adopcion_de_animales.repository.AnimalRepository;
import com.agustinretamozo.API_adopcion_de_animales.repository.FosterHomeRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class FosterHomeService implements IFosterHomeService {
    @Autowired
    AnimalRepository animalRepository;
    @Autowired
    FosterHomeRepository fosterHomeRepository;

    @Override
    public boolean ubicarAnimalEnHogar(Long animal_id) {
        Animal animal = animalRepository.findById(animal_id)
                .orElseThrow(() -> new EntityNotFoundException("El animal no existe"));
        if ("ADOPTED".equals(animal.getStatus())) {
            throw new IllegalStateException("No se puede asignar hogar a un animal adoptado");
        }

        FosterHome hogar = fosterHomeRepository
                .findAvailableHomes(PageRequest.of(0, 1))
                .stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No hay hogares con capacidad disponible"));

        if (!hogar.isActive()) {
            throw new RuntimeException("El hogar de transito no esta disponible");
        }
        animal.setHogar_de_transito(hogar);
        hogar.setCapacity_free(hogar.getCapacity_free() - 1);
        return true;
    }
}