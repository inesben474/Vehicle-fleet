package com.etap.gestion_parc_auto.models;
import java.time.LocalDate;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("CHAUFFEUR")
@Getter
@Setter
public class Chauffeur extends Utilisateur {
    

    @NotBlank(message = "Le numéro matricule (NMU) est obligatoire.")
    private String nmu;

    @NotBlank(message = "Le numéro de permis est obligatoire")
    private String numeroPermis;

    @NotNull(message = "La date d'expiration du permis est obligatoire")
    private LocalDate dateExpirationPermis;
}
