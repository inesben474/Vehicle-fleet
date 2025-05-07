package com.etap.gestion_parc_auto.models;

import java.time.LocalDate;

import com.etap.gestion_parc_auto.models.enums.EtatVehicule;
import com.etap.gestion_parc_auto.models.enums.Marque;
import com.etap.gestion_parc_auto.models.enums.Modele;
import com.etap.gestion_parc_auto.models.enums.TypeCarburant;
import com.etap.gestion_parc_auto.models.enums.TypeVehicule;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vehicules")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Le numéro d'immatriculation est obligatoire")
    @Column(nullable = false, unique = true, length = 20)
    private String immatriculation;

    @NotNull(message = "La marque est obligatoire")
    @Enumerated(EnumType.STRING)
    private Marque marque;

    @NotNull(message = "Le modèle est obligatoire")
    @Enumerated(EnumType.STRING)
    private Modele modele;

    @NotNull(message = "Le type de carburant est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeCarburant typeCarburant;

    @NotNull(message = "Le kilométrage actuel est obligatoire")
    @Min(value = 0, message = "Le kilométrage ne peut pas être négatif")
    private Integer kilometrageActuel;

    @NotNull(message = "La date de mise en circulation est obligatoire")
    private LocalDate dateMiseEnCirculation;

    @NotNull(message = "Le type de véhicule est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeVehicule typeVehicule;

    @NotNull(message = "L'état du véhicule est obligatoire")
    @Enumerated(EnumType.STRING)
    private EtatVehicule etat;

    @NotNull(message = "La consommation est obligatoire")
    @Min(value = 1, message = "La consommation doit être positive")
    private Double consommationLitrePar100Km;

    @ManyToOne
    @JoinColumn(name = "fournisseur_id")
    private Fournisseur fournisseur;

}
