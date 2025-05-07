package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etap.gestion_parc_auto.models.Maintenance;
import com.etap.gestion_parc_auto.models.enums.TypeIntervention;
import com.etap.gestion_parc_auto.models.enums.TypeMaintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
    List<Maintenance> findByVehiculeId(Long vehiculeId);
    List<Maintenance> findByDateMaintenance(LocalDate date);
    List<Maintenance> findByTypeMaintenance(TypeMaintenance typeMaintenance);
    List<Maintenance> findByTypeIntervention(TypeIntervention typeIntervention);

    Optional<Maintenance> findTopByVehiculeIdAndTypeMaintenanceOrderByDateMaintenanceDesc(Long vehiculeId, TypeMaintenance typeMaintenance);

}
