package com.agustinretamozo.API_adopcion_de_animales.dto;

import java.time.LocalDate;

import lombok.Builder;

@Builder
public record AnimalResponseDTO(
                long id,
                String name,
                String species,
                int age,
                String status,
                LocalDate created_at, Long foster_home_id) {
}