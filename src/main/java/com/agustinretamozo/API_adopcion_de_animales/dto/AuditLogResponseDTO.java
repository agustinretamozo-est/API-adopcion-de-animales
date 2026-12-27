package com.agustinretamozo.API_adopcion_de_animales.dto;

import java.sql.Date;
import java.time.LocalDate;

import lombok.Builder;

@Builder
public record AuditLogResponseDTO(long id, String entity_type, long entity_id, String action, String payload_summary,
        LocalDate created_at) {
}
