package com.etap.gestion_parc_auto.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.models.Alerte;
import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.Mission;
import com.etap.gestion_parc_auto.models.Personnel;
import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.enums.TypeAlerte;
import com.etap.gestion_parc_auto.services.AlerteService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/alertes")
@RequiredArgsConstructor
public class AlerteController {

    private final AlerteService alerteService;

    @PostMapping
    public ResponseEntity<Alerte> create(@Valid @RequestBody Alerte alerte) {
        Alerte saved = alerteService.create(alerte);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alerte> update(@PathVariable Long id, @Valid @RequestBody Alerte alerte) {
        Alerte updated = alerteService.update(id, alerte);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        alerteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alerte> getById(@PathVariable Long id) {
        Alerte alerte = alerteService.getById(id);
        return (alerte != null) ? ResponseEntity.ok(alerte) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<Alerte>> getAll() {
        return ResponseEntity.ok(alerteService.getAll());
    }

    @GetMapping("/vehicule/{id}")
    public ResponseEntity<List<Alerte>> findByVehicule(@PathVariable Long id) {
        Vehicule vehicule = new Vehicule();
        vehicule.setId(id);
        return ResponseEntity.ok(alerteService.findByVehicule(vehicule));
    }

    @GetMapping("/chauffeurs/{id}")
    public ResponseEntity<List<Alerte>> findByChauffeurs(@PathVariable Long id) {
        Chauffeur chauffeur = new Chauffeur();
        chauffeur.setId(id);
        return ResponseEntity.ok(alerteService.findByChauffeur(chauffeur));
    }
    
    @GetMapping("/personnels/{id}")
    public ResponseEntity<List<Alerte>> findByPersonnels(@PathVariable Long id) {
        Personnel personnel = new Personnel();
        personnel.setId(id);
        return ResponseEntity.ok(alerteService.findByPersonnel(personnel));
    }
    

    @GetMapping("/mission/{id}")
    public ResponseEntity<List<Alerte>> findByMission(@PathVariable Long id) {
        Mission mission = new Mission();
        mission.setId(id);
        return ResponseEntity.ok(alerteService.findByMission(mission));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Alerte>> findByType(@PathVariable TypeAlerte type) {
        return ResponseEntity.ok(alerteService.findByType(type));
    }

    @GetMapping("/dates")
    public ResponseEntity<List<Alerte>> findByDates(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        return ResponseEntity.ok(alerteService.findByDateBetween(debut, fin));
    }
}
