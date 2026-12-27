package com.agustinretamozo.API_adopcion_de_animales.dto;

import java.sql.Date;

import lombok.Builder;

@Builder
public record AnimalResponseDTO(
                long id,
                String name,
                String species,
                int age,
                String status,
                Date created_at, long foster_home_id) {
}