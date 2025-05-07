package com.etap.gestion_parc_auto.models;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @NotBlank(message = "Le lieu de départ est obligatoire")
    private String lieuDepart;

    @NotBlank(message = "Le lieu d'arrivée est obligatoire")
    private String lieuArrivee;

    @Min(value = 1, message = "La distance estimée doit être positive")
    private double distanceEstimeeKm;

    @ManyToOne
    @JoinColumn(name = "vehicule_id")
    @NotNull(message = "Le véhicule est obligatoire")
    @JsonIgnoreProperties("missions")
    private Vehicule vehicule;

    @ManyToOne
    @JoinColumn(name = "chauffeur_id")
    @NotNull(message = "Le chauffeur est obligatoire")
    @JsonIgnoreProperties("missions")
    private Chauffeur chauffeur;

    @ManyToMany
    @JoinTable(
        name = "mission_personnel",
        joinColumns = @JoinColumn(name = "mission_id"),
        inverseJoinColumns = @JoinColumn(name = "personnel_id")
    )
    @JsonIgnoreProperties("missions")
    private List<Personnel> personnels;

    private int nombreBons10L;
    private int nombreBons5L;
}
