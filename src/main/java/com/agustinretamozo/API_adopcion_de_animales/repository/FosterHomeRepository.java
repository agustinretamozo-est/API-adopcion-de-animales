package com.agustinretamozo.API_adopcion_de_animales.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.agustinretamozo.API_adopcion_de_animales.model.FosterHome;

public interface FosterHomeRepository extends JpaRepository<FosterHome, Long> {
    @Query("SELECT f FROM FosterHome f WHERE f.capacity_free > 0 AND f.active = true ORDER BY f.capacity_free DESC")
    Page<FosterHome> findAvailableHomes(Pageable pageable);

    boolean exitsByNameIgnoreCaseAndAdressIgnoreCase(String name, String adress);
}