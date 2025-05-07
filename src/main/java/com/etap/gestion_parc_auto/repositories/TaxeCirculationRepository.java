package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etap.gestion_parc_auto.models.TaxeCirculation;

public interface TaxeCirculationRepository extends JpaRepository<TaxeCirculation, Long> {
    
    // 🔵 Recherche par immatriculation du véhicule
    List<TaxeCirculation> findByVehiculeImmatriculationContainingIgnoreCase(String immatriculation);

    // 🔵 Recherche par période
    List<TaxeCirculation> findByPeriode(String periode);

    // 🔵 Recherche par montant
    List<TaxeCirculation> findByMontant(Double montant);

    List<TaxeCirculation> findByDatePaiement(LocalDate datePaiement);
    List<TaxeCirculation> findByDateFinBefore(LocalDate dateFin);
    List<TaxeCirculation> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);


}
