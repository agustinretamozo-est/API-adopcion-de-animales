package com.agustinretamozo.API_adopcion_de_animales.dto;

import java.sql.Date;

public record AuditLogResponseDTO(long id, String entity_type, long entity_id, String action, double payload_summary,
        Date created_at) {
}
