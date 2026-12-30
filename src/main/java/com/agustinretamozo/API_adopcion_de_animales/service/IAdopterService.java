package com.agustinretamozo.API_adopcion_de_animales.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agustinretamozo.API_adopcion_de_animales.dto.AdopterRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AdopterResponseDTO;

@Transactional
@Service
public interface IAdopterService {
    AdopterResponseDTO cargarAdopterNuevo(AdopterRequestDTO adopterDto);

    List<AdopterResponseDTO> traerAdoptantes();
}
