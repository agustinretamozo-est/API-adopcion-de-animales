package com.agustinretamozo.API_adopcion_de_animales.service;

import com.agustinretamozo.API_adopcion_de_animales.repository.AuditLogRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agustinretamozo.API_adopcion_de_animales.dto.AdoptionResponseDTO;
import com.agustinretamozo.API_adopcion_de_animales.mapper.Mapper;
import com.agustinretamozo.API_adopcion_de_animales.model.Adopter;
import com.agustinretamozo.API_adopcion_de_animales.model.Adoption;
import com.agustinretamozo.API_adopcion_de_animales.model.Animal;
import com.agustinretamozo.API_adopcion_de_animales.model.AuditLog;
import com.agustinretamozo.API_adopcion_de_animales.repository.AdopterRepository;
import com.agustinretamozo.API_adopcion_de_animales.repository.AdoptionRepository;
import com.agustinretamozo.API_adopcion_de_animales.repository.AnimalRepository;

@Transactional
@Service
public class AdoptionService implements IAdoptionService {
        @Autowired
        AdoptionRepository adoptionRepository;
        @Autowired
        AdopterRepository adopterRepository;
        @Autowired
        AnimalRepository animalRepository;
        @Autowired
        AuditLogRepository auditLogRepository;

        @Override
        public List<AdoptionResponseDTO> traerAdopciones() {
                return adoptionRepository.findAll().stream().map(Mapper::toDto).toList();
        }

        @Override
        public AdoptionResponseDTO crearSolicitudAdopcion(Long animal_id, Long adopter_id) {
                Animal animal = animalRepository.findById(animal_id)
                                .orElseThrow(() -> new EntityNotFoundException("Animal no encontrado"));
                Adopter adopter = adopterRepository.findById(adopter_id)
                                .orElseThrow(() -> new EntityNotFoundException("Adopter no encontrado"));

                if (animal.getStatus().equals("ADOPTED")) {
                        throw new IllegalStateException("El animal ya fue adoptado");
                }

                Adoption adopcion = Adoption.builder()
                                .animal_id(animal_id)
                                .adopter_id(adopter_id)
                                .status("PENDING")
                                .submitted_at(LocalDate.now())
                                .build();
                Adoption adopcionGuardada = adoptionRepository.save(adopcion);

                // Retorna un objeto de tipo AdopcionResponseDTO
                return Mapper.toDto(adopcionGuardada);
        }

        @Transactional
        @Override
        public AdoptionResponseDTO aprobarSolicitud(long adoption_id) {
                Adoption adoption = adoptionRepository.findById(adoption_id)
                                .orElseThrow(() -> new EntityNotFoundException("Adopcion no encontrada"));
                Animal animal = animalRepository.findById(adoption.getAnimal_id())
                                .orElseThrow(() -> new EntityNotFoundException("Animal no encontrado"));
                Adopter adopter = adopterRepository.findById(adoption.getAdopter_id())
                                .orElseThrow(() -> new EntityNotFoundException("Adopter no encontrado"));

                if (adoption.getStatus().equals("APPROVED") || animal.getStatus().equals("ADOPTED")) {
                        throw new EntityNotFoundException(
                                        "La adopcion ya fue aprobado anteriormente o el animal ya fue adoptado");
                }

                adoption.setStatus("APPROVED");
                adoption.setDecided_at(LocalDate.now());
                animal.setStatus("ADOPTED");
                AuditLog audit = AuditLog.builder()
                                .entity_type("ADOPTION")
                                .entity_id(adoption_id)
                                .action("APPROVED")
                                .payload_summary(String.format(
                                                "adoptionId=%d, animalId=%d, adopterId=%d, status: PENDING -> APPROVED, decidedAt=%s",
                                                adoption.getId(),
                                                animal.getId(),
                                                adopter.getId(),
                                                adoption.getDecided_at()))
                                .created_at(LocalDate.now())
                                .build();
                auditLogRepository.save(audit);

                List<Adoption> adopciones = adoptionRepository.findPendingByAnimalId(adoption.getAnimal_id(),
                                "PENDING");
                // Rechazar las demas solicitudes de esta adopcion que esten en pendiente
                for (Adoption a : adopciones) {
                        if (!Objects.equals(a.getId(), adoption.getId())) {
                                a.setStatus("REJECTED");
                                a.setDecided_at(LocalDate.now());
                        }
                }
                // Retorna un objeto de tipo AdoptionResponseDTO
                return Mapper.toDto(adoption);
        }
}
