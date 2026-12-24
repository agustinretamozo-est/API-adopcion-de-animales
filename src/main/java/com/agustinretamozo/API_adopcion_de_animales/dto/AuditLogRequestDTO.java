package com.agustinretamozo.API_adopcion_de_animales.dto;

public record AuditLogRequestDTO(String entity_type, long entity_id, String action, double payload_summary) {

}
