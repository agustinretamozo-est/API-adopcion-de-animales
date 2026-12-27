package com.agustinretamozo.API_adopcion_de_animales.service;

import java.util.List;

import com.agustinretamozo.API_adopcion_de_animales.dto.AdoptionResponseDTO;

public interface IAdoptionService {
    List<AdoptionResponseDTO> traerAdopciones();

    AdoptionResponseDTO aprobarSolicitud(long adoption_id);

    AdoptionResponseDTO crearSolicitudAdopcion(Long animal_id, Long adopter_id);

}
