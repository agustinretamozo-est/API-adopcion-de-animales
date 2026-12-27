package com.agustinretamozo.API_adopcion_de_animales.dto;

import lombok.Builder;

@Builder
public record AdopterResponseDTO(Long id, String full_name, String email, Boolean verified) {

}
