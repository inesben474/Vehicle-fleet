package com.etap.gestion_parc_auto.models;

import com.etap.gestion_parc_auto.models.enums.TypePersonnel;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("PERSONNEL")
@Getter
@Setter
public class Personnel extends Utilisateur {

    @NotBlank(message = "Le numéro matricule (NMU) est obligatoire.")
    private String nmu;

    @NotNull(message = "Le type du personnel est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypePersonnel typePersonnel;
}
