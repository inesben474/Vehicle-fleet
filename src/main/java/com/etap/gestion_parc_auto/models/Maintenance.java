package com.etap.gestion_parc_auto.models;

import java.time.LocalDate;

import com.etap.gestion_parc_auto.models.enums.TypeIntervention;
import com.etap.gestion_parc_auto.models.enums.TypeMaintenance;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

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
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "maintenances")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Le type d'intervention est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeIntervention typeIntervention;

    @NotNull(message = "Le type de maintenance est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeMaintenance typeMaintenance;

    @NotNull(message = "La date de la maintenance est obligatoire")
    private LocalDate dateMaintenance;

    @Min(value = 0, message = "Le coût ne peut pas être négatif")
    private Double cout;

    @Size(max = 255, message = "Les remarques ne doivent pas dépasser 255 caractères")
    private String remarques;

    @NotNull(message = "Le véhicule concerné est obligatoire")
    @ManyToOne
    @JoinColumn(name = "vehicule_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // 🔥 Ajoute cette ligne
    private Vehicule vehicule;

    @ManyToOne
    @JoinColumn(name = "fournisseur_id")
    private Fournisseur fournisseur;

}
