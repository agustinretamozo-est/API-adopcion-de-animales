package com.agustinretamozo.API_adopcion_de_animales.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.agustinretamozo.API_adopcion_de_animales.dto.FosterHomeRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.FosterHomeResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.mapper.Mapper;
import com.agustinretamozo.API_adopcion_de_animales.model.Animal;
import com.agustinretamozo.API_adopcion_de_animales.model.FosterHome;
import com.agustinretamozo.API_adopcion_de_animales.repository.AnimalRepository;
import com.agustinretamozo.API_adopcion_de_animales.repository.FosterHomeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class FosterHomeService implements IFosterHomeService {
    private final AnimalRepository animalRepository;
    private final FosterHomeRepository fosterHomeRepository;

    public FosterHomeService(AnimalRepository animalRepository, FosterHomeRepository fosterHomeRepository) {
        this.animalRepository = animalRepository;
        this.fosterHomeRepository = fosterHomeRepository;
    }

    @Override
    public boolean ubicarAnimalEnHogar(Long animal_id) {
        Animal animal = animalRepository.findById(animal_id)
                .orElseThrow(() -> new EntityNotFoundException("El animal no existe"));

        if ("ADOPTED".equals(animal.getStatus())) {
            throw new IllegalStateException("El animal aun no fue adoptado");
        }
        if (animal.getHogar_de_transito() != null) {
            throw new IllegalStateException("El animal ya tiene un hogar asignado");
        }

        FosterHome hogar = fosterHomeRepository
                .findAvailableHomes(PageRequest.of(0, 1))
                .stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No hay hogares con capacidad disponible"));

        animal.setHogar_de_transito(hogar);
        hogar.setCapacity_free(hogar.getCapacity_free() - 1);
        return true;
    }

    @Override
    public FosterHomeResponseDTO cargarHogarNuevo(FosterHomeRequestDTO fosterHomeDto) {
        if (fosterHomeRepository.exitsByNameIgnoreCaseAndAdressIgnoreCase(fosterHomeDto.name(),
                fosterHomeDto.adress())) {
            throw new IllegalStateException("El hogar ya existe en el sistema");
        }
        FosterHome hogar = FosterHome.builder()
                .name(fosterHomeDto.name())
                .adress(fosterHomeDto.adress())
                .capacity(fosterHomeDto.capacity())
                .active(true)
                .capacity_free(fosterHomeDto.capacity())
                .build();

        fosterHomeRepository.save(hogar);
        return Mapper.toDto(hogar);
    }

    @Override
    public List<FosterHomeResponseDTO> traerHogares() {
        return fosterHomeRepository.findAll().stream().map(Mapper::toDto).toList();
    }

}