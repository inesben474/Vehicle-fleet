package com.etap.gestion_parc_auto.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etap.gestion_parc_auto.models.Fournisseur;
import com.etap.gestion_parc_auto.models.enums.TypeFournisseur;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {

    List<Fournisseur> findByNomContainingIgnoreCase(String nom);

    List<Fournisseur> findByPrenomContainingIgnoreCase(String prenom);

    List<Fournisseur> findByEmailContainingIgnoreCase(String email);

    List<Fournisseur> findByTelephoneContaining(String telephone);

    List<Fournisseur> findByType(TypeFournisseur type);
}

