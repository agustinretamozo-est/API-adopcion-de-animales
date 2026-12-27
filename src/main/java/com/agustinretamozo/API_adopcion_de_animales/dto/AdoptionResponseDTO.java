package com.agustinretamozo.API_adopcion_de_animales.dto;

import java.time.LocalDate;

import org.springframework.cglib.core.Local;

import lombok.Builder;

@Builder
public record AdoptionResponseDTO(long id, long animal_id,
                long adopter_id,
                String status,
                LocalDate submitted_at,
                LocalDate decided_at) {
}
