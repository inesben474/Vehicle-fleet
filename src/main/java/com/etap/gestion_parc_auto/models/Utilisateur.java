package com.etap.gestion_parc_auto.models;

import com.etap.gestion_parc_auto.models.enums.Role;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@JsonTypeInfo(
  use = JsonTypeInfo.Id.NAME,
  include = JsonTypeInfo.As.PROPERTY,
  property = "type"
)
@JsonSubTypes({
  @JsonSubTypes.Type(value = Chauffeur.class, name = "CHAUFFEUR"),
  @JsonSubTypes.Type(value = Personnel.class, name = "PERSONNEL"),
  @JsonSubTypes.Type(value = Responsable.class, name = "RESPONSABLE"),
  @JsonSubTypes.Type(value = Administrateur.class, name = "ADMINISTRATEUR")
})

@Entity
@Data
@Table(name = "utilisateurs")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_utilisateur")
public abstract class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @Column(unique = true)
    @NotBlank(message = "Le login (email) est obligatoire")
    @Email(message = "Le login doit être un email valide")
    private String login;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = true) // 👈 ajoute ceci
    private String motDePasse;

    @Column(unique = true)
    @NotBlank(message = "Le numéro de téléphone est obligatoire")
    private String numTel;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "inscription_complete")
    private boolean inscriptionComplete = false;
}
