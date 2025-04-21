package com.etap.gestion_parc_auto.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("RESPONSABLE")
public class Responsable extends Utilisateur {
}

