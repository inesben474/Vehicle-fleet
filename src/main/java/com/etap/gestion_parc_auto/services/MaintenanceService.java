package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Maintenance;
import com.etap.gestion_parc_auto.models.enums.TypeIntervention;
import com.etap.gestion_parc_auto.models.enums.TypeMaintenance;
import com.etap.gestion_parc_auto.repositories.MaintenanceRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MaintenanceService {

    private final MaintenanceRepository repository;

    public Maintenance save(Maintenance m) {
        return repository.save(m);
    }

    public List<Maintenance> getAll() {
        return repository.findAll();
    }

    public Optional<Maintenance> getById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Maintenance> findByVehiculeId(Long id) {
        return repository.findByVehiculeId(id);
    }

    public List<Maintenance> findByDateMaintenance(LocalDate date) {
        return repository.findByDateMaintenance(date);
    }

    public List<Maintenance> findByTypeMaintenance(TypeMaintenance type) {
        return repository.findByTypeMaintenance(type);
    }

    public List<Maintenance> findByTypeIntervention(TypeIntervention type) {
        return repository.findByTypeIntervention(type);
    }

}