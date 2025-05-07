package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etap.gestion_parc_auto.models.VisiteTechnique;

public interface VisiteTechniqueRepository extends JpaRepository<VisiteTechnique, Long> {
    
    List<VisiteTechnique> findByVehiculeImmatriculationContainingIgnoreCase(String immatriculation);

    List<VisiteTechnique> findByDateVisite(LocalDate dateVisite);

    List<VisiteTechnique> findByResultatContainingIgnoreCase(String resultat);
    List<VisiteTechnique> findByDateExpirationBetween(LocalDate debut, LocalDate fin);
    List<VisiteTechnique> findByDateExpirationBefore(LocalDate date);
    

}
