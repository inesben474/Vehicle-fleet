package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etap.gestion_parc_auto.models.Mission;

public interface MissionRepository extends JpaRepository<Mission, Long> {

    List<Mission> findByChauffeurId(Long chauffeurId);
    List<Mission> findByVehiculeId(Long vehiculeId);
    List<Mission> findByLieuDepartContainingIgnoreCase(String lieuDepart);
    List<Mission> findByLieuArriveeContainingIgnoreCase(String lieuArrivee);
    List<Mission> findByDateDebut(LocalDate dateDepart);
    List<Mission> findByDateFin(LocalDate dateRetour);

}
