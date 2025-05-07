package com.etap.gestion_parc_auto.models;

import java.time.LocalDateTime;
import java.util.List;

import com.etap.gestion_parc_auto.models.enums.TypeAlerte;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "alertes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alerte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Le type d'alerte est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeAlerte type;

    @NotBlank(message = "La description de l'alerte est obligatoire")
    private String description;

    @NotNull(message = "La date de l'alerte est obligatoire")
    private LocalDateTime dateAlerte;

    // Véhicule concerné par l'alerte
    @ManyToOne
    @JoinColumn(name = "vehicule_id", nullable = false)
    private Vehicule vehicule;

    // Mission en cours (optionnelle)
    @ManyToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    @ManyToMany
    @JoinTable(name = "alerte_chauffeurs", joinColumns = @JoinColumn(name = "alerte_id"), inverseJoinColumns = @JoinColumn(name = "chauffeur_id"))
    private List<Chauffeur> chauffeurs;
    
    @ManyToMany
    @JoinTable(name = "alerte_personnels", joinColumns = @JoinColumn(name = "alerte_id"), inverseJoinColumns = @JoinColumn(name = "personnel_id"))
    private List<Personnel> personnels;
    


    // Utilisateur ayant créé l'alerte (chauffeur, personnel ou administrateur)
    @ManyToOne
    @JoinColumn(name = "cree_par_id")
    private Utilisateur creePar;
}
