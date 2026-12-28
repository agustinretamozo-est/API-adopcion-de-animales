package com.agustinretamozo.API_adopcion_de_animales.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.agustinretamozo.API_adopcion_de_animales.model.Adoption;

public interface AdoptionRepository extends JpaRepository<Adoption, Long> {
    @Query("SELECT a FROM Adoption a WHERE a.animal_id = :animalId AND a.status = :status")
    List<Adoption> findPendingByAnimalId(@Param("animal_id") Long animal_id, @Param("status") String status);

}
