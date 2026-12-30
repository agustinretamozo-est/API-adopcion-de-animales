package com.agustinretamozo.API_adopcion_de_animales.dto;

import lombok.Builder;

@Builder
public record FosterHomeResponseDTO(long id, String name, String adress, long capacity, boolean active,
        long capacity_free) {

}
