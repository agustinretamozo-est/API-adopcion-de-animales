package com.agustinretamozo.API_adopcion_de_animales.model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    // Tipo de entidad que se audito, por ejemplo una adopcion para aprobar o
    // rechazarla o un animal para marcarlo como adoptado
    private String entity_type;
    private long entity_id;
    // La accion que se realizo en la auditoria, por ejemplo APPROVED si se aprobo
    // una adopcion o CREATED si se se creo una adopcion
    private String action;

    private String payload_summary;
    private LocalDate created_at;

}
