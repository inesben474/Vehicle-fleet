package com.etap.gestion_parc_auto.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
@DiscriminatorValue("RESPONSABLE")
public class Responsable extends Utilisateur {
    @NotBlank(message = "Le numéro matricule (NMU) est obligatoire.")
    private String nmu;

}

