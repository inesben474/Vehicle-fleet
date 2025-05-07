package com.etap.gestion_parc_auto.models;

import java.util.List;

import com.etap.gestion_parc_auto.models.enums.TypeFournisseur;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "fournisseurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Fournisseur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du fournisseur est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom du fournisseur est obligatoire")
    private String prenom;


    @NotBlank(message = "L'adresse est obligatoire")
    private String adresse;

    @NotBlank(message = "Le numéro de téléphone est obligatoire")
    @Pattern(regexp = "\\d{8}", message = "Le numéro de téléphone doit contenir 8 chiffres")
    private String telephone;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    private String email;

    @NotNull(message = "Le type de fournisseur est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeFournisseur type;

    // Relations
    @OneToMany(mappedBy = "fournisseur")
    @JsonIgnoreProperties("fournisseur")
    private List<ContratAssurance> contratsAssurance;

    @OneToMany(mappedBy = "fournisseur")
    @JsonIgnoreProperties("fournisseur")
    private List<Maintenance> maintenances;

    @OneToMany(mappedBy = "fournisseur")
    @JsonIgnoreProperties("fournisseur")
    private List<VisiteTechnique> visitesTechniques;

    @OneToMany(mappedBy = "fournisseur")
    @JsonIgnoreProperties("fournisseur")
    private List<Vehicule> vehicules;
}
