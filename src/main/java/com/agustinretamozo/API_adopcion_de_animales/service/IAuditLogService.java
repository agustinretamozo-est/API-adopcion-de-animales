package com.agustinretamozo.API_adopcion_de_animales.service;

import java.util.List;

import com.agustinretamozo.API_adopcion_de_animales.dto.AuditLogRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AuditLogResponseDTO;

public interface IAuditLogService {
    AuditLogResponseDTO crearAuditoria(AuditLogRequestDTO auditLogDto);

    List<AuditLogResponseDTO> traerAuditorias();
}
