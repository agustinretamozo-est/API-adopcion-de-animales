package com.agustinretamozo.API_adopcion_de_animales.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Builder
@Getter
@Setter
public class FosterHome {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private long capacity;
    private long capacity_free;
    private boolean active;
    @OneToMany
    @JoinColumn(name = "animal_id")
    List<Animal> lista_de_animales;
}
