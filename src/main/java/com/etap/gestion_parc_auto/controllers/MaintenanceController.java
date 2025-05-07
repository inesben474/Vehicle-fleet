package com.etap.gestion_parc_auto.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.models.Maintenance;
import com.etap.gestion_parc_auto.models.enums.TypeIntervention;
import com.etap.gestion_parc_auto.models.enums.TypeMaintenance;
import com.etap.gestion_parc_auto.services.MaintenanceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final MaintenanceService service;

    @PostMapping
    public ResponseEntity<Maintenance> create(@Valid @RequestBody Maintenance m) {
        return ResponseEntity.ok(service.save(m));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Maintenance> update(@PathVariable Long id, @Valid @RequestBody Maintenance updated) {
        updated.setId(id); // 🔥 Très important pour que JPA détecte que c’est une mise à jour
        return ResponseEntity.ok(service.save(updated));
    }
    

    @GetMapping
    public ResponseEntity<List<Maintenance>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Recherches avancées

    @GetMapping("/vehicule/{vehiculeId}")
    public ResponseEntity<List<Maintenance>> getByVehicule(@PathVariable Long vehiculeId) {
        return ResponseEntity.ok(service.findByVehiculeId(vehiculeId));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Maintenance>> getByDate(@PathVariable String date) {
        return ResponseEntity.ok(service.findByDateMaintenance(LocalDate.parse(date)));
    }

    @GetMapping("/type-maintenance/{type}")
    public ResponseEntity<List<Maintenance>> getByTypeMaintenance(@PathVariable TypeMaintenance type) {
        return ResponseEntity.ok(service.findByTypeMaintenance(type));
    }

    @GetMapping("/type-intervention/{type}")
    public ResponseEntity<List<Maintenance>> getByTypeIntervention(@PathVariable TypeIntervention type) {
        return ResponseEntity.ok(service.findByTypeIntervention(type));
    }
}
