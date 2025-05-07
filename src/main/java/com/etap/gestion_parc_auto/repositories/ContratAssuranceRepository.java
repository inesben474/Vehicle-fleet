package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etap.gestion_parc_auto.models.ContratAssurance;

@Repository
public interface ContratAssuranceRepository extends JpaRepository<ContratAssurance, Long> {
    // Ici tu peux ajouter plus tard des méthodes personnalisées si besoin
    List<ContratAssurance> findByDateFinBetween(LocalDate debut, LocalDate fin);
    List<ContratAssurance> findByDateFinBefore(LocalDate date);


}