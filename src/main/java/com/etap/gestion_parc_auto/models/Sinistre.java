package com.etap.gestion_parc_auto.models;

import java.time.LocalDate;

import com.etap.gestion_parc_auto.models.enums.EtatApresSinistre;
import com.etap.gestion_parc_auto.models.enums.ResponsabiliteSinistre;
import com.etap.gestion_parc_auto.models.enums.TypeSinistre;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sinistres")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sinistre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le lieu du sinistre est obligatoire")
    private String lieu;

    @NotBlank(message = "La description du sinistre est obligatoire")
    private String description;

    @NotNull(message = "La date du sinistre est obligatoire")
    private LocalDate date;

    @NotNull(message = "Le véhicule concerné est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vehicule_id") // correspond à ta base
    private Vehicule vehicule;

    @NotNull(message = "Le chauffeur concerné est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "chauffeur_id") // correspond à ta base
    private Chauffeur chauffeur;

    @Column(name = "etat_apres_sinistre")  // nom en base
    @Enumerated(EnumType.STRING)
    @NotNull(message = "L'état du véhicule après sinistre est obligatoire")
    private EtatApresSinistre etatApresSinistre;


    @NotNull(message = "Le type du sinistre est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeSinistre type;

    @NotNull(message = "La responsabilité au sinistre est obligatoire")
    @Enumerated(EnumType.STRING)
    private ResponsabiliteSinistre responsabilite;
}
