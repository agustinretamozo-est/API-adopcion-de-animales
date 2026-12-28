package com.agustinretamozo.API_adopcion_de_animales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.agustinretamozo.API_adopcion_de_animales.model.Animal;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    boolean existsByNameIgnoreCaseAndSpeciesIgnoreCase(String name, String species);
}
