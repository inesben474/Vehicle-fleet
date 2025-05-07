package com.etap.gestion_parc_auto.controllers;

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

import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.enums.EtatVehicule;
import com.etap.gestion_parc_auto.models.enums.Marque;
import com.etap.gestion_parc_auto.models.enums.Modele;
import com.etap.gestion_parc_auto.models.enums.TypeCarburant;
import com.etap.gestion_parc_auto.models.enums.TypeVehicule;
import com.etap.gestion_parc_auto.services.VehiculeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final VehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<Vehicule> createVehicule(@Valid @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.createVehicule(vehicule));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> updateVehicule(@PathVariable Long id, @Valid @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.updateVehicule(id, vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Vehicule>> getAllVehicules() {
        return ResponseEntity.ok(vehiculeService.getAllVehicules());
    }

    @GetMapping("/immatriculation/{immatriculation}")
    public ResponseEntity<Vehicule> getByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.getVehiculeByImmatriculation(immatriculation)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/marque/{marque}")
    public ResponseEntity<List<Vehicule>> searchByMarque(@PathVariable Marque marque) {
        return ResponseEntity.ok(vehiculeService.searchByMarque(marque));
    }

    @GetMapping("/modele/{modele}")
    public ResponseEntity<List<Vehicule>> searchByModele(@PathVariable Modele modele) {
        return ResponseEntity.ok(vehiculeService.searchByModele(modele));
    }

    @GetMapping("/type-carburant/{typeCarburant}")
    public ResponseEntity<List<Vehicule>> searchByTypeCarburant(@PathVariable TypeCarburant typeCarburant) {
        return ResponseEntity.ok(vehiculeService.searchByTypeCarburant(typeCarburant));
    }

    @GetMapping("/type-vehicule/{typeVehicule}")
    public ResponseEntity<List<Vehicule>> searchByTypeVehicule(@PathVariable TypeVehicule typeVehicule) {
        return ResponseEntity.ok(vehiculeService.searchByTypeVehicule(typeVehicule));
    }

    @GetMapping("/etat/{etat}")
    public ResponseEntity<List<Vehicule>> searchByEtat(@PathVariable EtatVehicule etat) {
        return ResponseEntity.ok(vehiculeService.searchByEtat(etat));
    }
}
