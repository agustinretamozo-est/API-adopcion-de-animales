package com.agustinretamozo.API_adopcion_de_animales.service;

import java.util.List;

import com.agustinretamozo.API_adopcion_de_animales.dto.AdopterRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AdopterResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.mapper.Mapper;
import com.agustinretamozo.API_adopcion_de_animales.model.Adopter;
import com.agustinretamozo.API_adopcion_de_animales.repository.AdopterRepository;

public class AdopterService implements IAdopterService {
    private final AdopterRepository adopterRepository;

    public AdopterService(AdopterRepository adopterRepository) {
        this.adopterRepository = adopterRepository;
    }

    @Override
    public AdopterResponseDTO cargarAdopterNuevo(AdopterRequestDTO adopterDto) {
        if (adopterRepository.findByEmail(adopterDto.email())) {
            throw new IllegalStateException("El adoptante ya esta registrado en el sistema");
        }
        Adopter adopter = Adopter.builder()
                .full_name(adopterDto.full_name())
                .email(adopterDto.email())
                .verified(false) // Esto comienza valiendo false hasta que se verifique su perfil mediante una
                                 // audicion (eso lo implementare en el futuro)
                .build();

        adopterRepository.save(adopter);
        return Mapper.toDto(adopter);
    }

    @Override
    public List<AdopterResponseDTO> traerAdoptantes() {
        return adopterRepository.findAll().stream().map(Mapper::toDto).toList();
    }

}
