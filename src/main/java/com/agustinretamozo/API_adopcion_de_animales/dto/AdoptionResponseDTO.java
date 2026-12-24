package com.agustinretamozo.API_adopcion_de_animales.dto;

import java.sql.Date;

public record AdoptionResponseDTO(long id, long animal_id,
        long adopter_id,
        String status,
        Date submitted_at,
        Date decided_at) {
}
