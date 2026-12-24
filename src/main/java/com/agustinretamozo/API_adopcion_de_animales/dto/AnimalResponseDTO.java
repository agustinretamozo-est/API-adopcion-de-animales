package com.agustinretamozo.API_adopcion_de_animales.dto;

import java.sql.Date;

public record AnimalResponseDTO(
        long id,
        String name,
        String species,
        int age,
        String status,
        Date created_at) {
}