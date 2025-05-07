package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etap.gestion_parc_auto.models.Alerte;
import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.Mission;
import com.etap.gestion_parc_auto.models.Personnel;
import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.enums.TypeAlerte;

public interface AlerteRepository extends JpaRepository<Alerte, Long> {
    List<Alerte> findByVehicule(Vehicule vehicule);
    List<Alerte> findByChauffeursContaining(Chauffeur chauffeur);
    List<Alerte> findByPersonnelsContaining(Personnel personnel);
    List<Alerte> findByMission(Mission mission);
    List<Alerte> findByDateAlerteBetween(LocalDateTime debut, LocalDateTime fin);
    boolean existsByDescriptionContainingAndVehiculeId(String description, Long vehiculeId);
    List<Alerte> findByType(TypeAlerte type);
    
}