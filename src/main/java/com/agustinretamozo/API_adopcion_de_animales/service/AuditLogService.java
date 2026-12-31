package com.agustinretamozo.API_adopcion_de_animales.service;

import java.time.LocalDate;
import java.util.List;

import com.agustinretamozo.API_adopcion_de_animales.dto.AuditLogRequestDTO;
import com.agustinretamozo.API_adopcion_de_animales.dto.AuditLogResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.mapper.Mapper;
import com.agustinretamozo.API_adopcion_de_animales.model.AuditLog;
import com.agustinretamozo.API_adopcion_de_animales.repository.AuditLogRepository;

public class AuditLogService implements IAuditLogService {
    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public AuditLogResponseDTO crearAuditoria(AuditLogRequestDTO auditLogDto) {
        AuditLog auditoria = AuditLog.builder()
                .entity_type(auditLogDto.entity_type())
                .entity_id(auditLogDto.entity_id())
                .action(auditLogDto.action())
                .payload_summary(auditLogDto.payload_summary())
                .created_at(LocalDate.now())
                .build();
        auditLogRepository.save(auditoria);
        return Mapper.toDto(auditoria);
    }

    @Override
    public List<AuditLogResponseDTO> traerAuditorias() {
        return auditLogRepository.findAll().stream().map(Mapper::toDto).toList();
    }

}
