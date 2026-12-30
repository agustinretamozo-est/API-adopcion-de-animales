package com.agustinretamozo.API_adopcion_de_animales.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agustinretamozo.API_adopcion_de_animales.model.Adopter;

public interface AdopterRepository extends JpaRepository<Adopter, Long> {

    boolean findByEmail(String email);

}
