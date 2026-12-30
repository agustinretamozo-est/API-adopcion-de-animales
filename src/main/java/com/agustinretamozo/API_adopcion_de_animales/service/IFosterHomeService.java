package com.agustinretamozo.API_adopcion_de_animales.service;

import java.util.List;

import com.agustinretamozo.API_adopcion_de_animales.dto.FosterHomeRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.FosterHomeResponseDTO;

public interface IFosterHomeService {
    FosterHomeResponseDTO cargarHogarNuevo(FosterHomeRequestDTO fosterHomeDto);

    List<FosterHomeResponseDTO> traerHogares();

    boolean ubicarAnimalEnHogar(Long animal_id);
}
