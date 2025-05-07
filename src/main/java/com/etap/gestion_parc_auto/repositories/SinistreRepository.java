package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etap.gestion_parc_auto.models.Sinistre;
import com.etap.gestion_parc_auto.models.enums.EtatApresSinistre;
import com.etap.gestion_parc_auto.models.enums.ResponsabiliteSinistre;
import com.etap.gestion_parc_auto.models.enums.TypeSinistre;

public interface SinistreRepository extends JpaRepository<Sinistre, Long> {
    List<Sinistre> findByVehiculeId(Long id);
    List<Sinistre> findByChauffeurId(Long id);
    List<Sinistre> findByDate(LocalDate date);
    List<Sinistre> findByEtatApresSinistre(EtatApresSinistre etat);
    List<Sinistre> findByType(TypeSinistre type);
    List<Sinistre> findByResponsabilite(ResponsabiliteSinistre r);
    List<Sinistre> findByLieuContainingIgnoreCase(String lieu);
}
