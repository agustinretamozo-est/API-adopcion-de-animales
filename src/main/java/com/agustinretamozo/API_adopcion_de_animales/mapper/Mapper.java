package com.agustinretamozo.API_adopcion_de_animales.mapper;

import com.agustinretamozo.API_adopcion_de_animales.dto.AdopterResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AdoptionResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AnimalResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AuditLogResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.FosterHomeResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.model.Adopter;
import com.agustinretamozo.API_adopcion_de_animales.model.Adoption;
import com.agustinretamozo.API_adopcion_de_animales.model.Animal;
import com.agustinretamozo.API_adopcion_de_animales.model.AuditLog;
import com.agustinretamozo.API_adopcion_de_animales.model.FosterHome;

public final class Mapper {

    private Mapper() {
    }

    public static AnimalResponseDTO toDto(Animal animal) {
        if (animal == null) {
            return null;
        }
        FosterHome home = animal.getHogar_de_transito();
        return AnimalResponseDTO.builder()
                .id(animal.getId())
                .name(animal.getName())
                .species(animal.getSpecies())
                .age(animal.getAge())
                .status(animal.getStatus())
                .created_at(animal.getCreated_at())
                .foster_home_id(home != null ? home.getId() : null)
                .build();
    }

    public static AdoptionResponseDTO toDto(Adoption adoption) {
        if (adoption == null) {
            return null;
        }
        return AdoptionResponseDTO.builder()
                .id(adoption.getId())
                .animal_id(adoption.getAnimal_id())
                .adopter_id(adoption.getAdopter_id())
                .status(adoption.getStatus())
                .decided_at(adoption.getDecided_at())
                .submitted_at(adoption.getSubmitted_at())
                .build();
    }

    public static AdopterResponseDTO toDto(Adopter adopter) {
        if (adopter == null) {
            return null;
        }
        return AdopterResponseDTO.builder()
                .id(adopter.getId())
                .full_name(adopter.getFull_name())
                .email(adopter.getEmail())
                .verified(adopter.isVerified())
                .build();
    }

    public static FosterHomeResponseDTO toDto(FosterHome home) {
        if (home == null) {
            return null;
        }
        return FosterHomeResponseDTO.builder()
                .id(home.getId())
                .name(home.getName())
                .active(home.isActive())
                .capacity_free(home.getCapacity_free())
                .capacity(home.getCapacity())
                .build();
    }

    public static AuditLogResponseDTO toDto(AuditLog log) {
        if (log == null) {
            return null;
        }
        return AuditLogResponseDTO.builder()
                .id(log.getId())
                .entity_type(log.getEntity_type())
                .entity_id(log.getEntity_id())
                .action(log.getAction())
                .payload_summary(log.getPayload_summary())
                .created_at(log.getCreated_at())
                .build();
    }
}
