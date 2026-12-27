package com.agustinretamozo.API_adopcion_de_animales.repository;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.data.repository.query.Param;

import com.agustinretamozo.API_adopcion_de_animales.model.Adoption;
import com.agustinretamozo.API_adopcion_de_animales.model.FosterHome;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

public interface FosterHomeRepository extends JpaRepository<FosterHome, Long> {
    @Query("SELECT f FROM FosterHome f WHERE f.capacity_free > 0 ORDER BY f.capacity_free DESC")
    Page<FosterHome> findAvailableHomes(Pageable pageable);
}