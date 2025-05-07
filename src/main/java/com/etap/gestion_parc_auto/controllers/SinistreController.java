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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.models.Sinistre;
import com.etap.gestion_parc_auto.models.enums.EtatApresSinistre;
import com.etap.gestion_parc_auto.models.enums.ResponsabiliteSinistre;
import com.etap.gestion_parc_auto.models.enums.TypeSinistre;
import com.etap.gestion_parc_auto.services.SinistreService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sinistres")
@RequiredArgsConstructor
public class SinistreController {

    private final SinistreService sinistreService;

    @PostMapping
    public ResponseEntity<Sinistre> createSinistre(@Valid @RequestBody Sinistre sinistre) {
        return ResponseEntity.ok(sinistreService.saveSinistre(sinistre));
    }

    @GetMapping
    public ResponseEntity<List<Sinistre>> getAll() {
        return ResponseEntity.ok(sinistreService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sinistre> getById(@PathVariable Long id) {
        return ResponseEntity.of(sinistreService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sinistre> updateSinistre(@PathVariable Long id, @Valid @RequestBody Sinistre sinistre) {
        return ResponseEntity.ok(sinistreService.updateSinistre(id, sinistre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSinistre(@PathVariable Long id) {
        sinistreService.deleteSinistre(id);
        return ResponseEntity.noContent().build();
    }

    // Recherches par critères

    @GetMapping("/vehicule/{id}")
    public ResponseEntity<List<Sinistre>> getByVehicule(@PathVariable Long id) {
        return ResponseEntity.ok(sinistreService.getByVehiculeId(id));
    }

    @GetMapping("/chauffeur/{id}")
    public ResponseEntity<List<Sinistre>> getByChauffeur(@PathVariable Long id) {
        return ResponseEntity.ok(sinistreService.getByChauffeurId(id));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Sinistre>> getByDate(@PathVariable String date) {
        return ResponseEntity.ok(sinistreService.getByDate(LocalDate.parse(date)));
    }

    @GetMapping("/etat/{etat}")
    public ResponseEntity<List<Sinistre>> getByEtat(@PathVariable EtatApresSinistre etat) {
        return ResponseEntity.ok(sinistreService.getByEtat(etat));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Sinistre>> getByType(@PathVariable TypeSinistre type) {
        return ResponseEntity.ok(sinistreService.getByType(type));
    }

    @GetMapping("/responsabilite/{responsabilite}")
    public ResponseEntity<List<Sinistre>> getByResponsabilite(@PathVariable ResponsabiliteSinistre responsabilite) {
        return ResponseEntity.ok(sinistreService.getByResponsabilite(responsabilite));
    }

    @GetMapping("/lieu")
    public ResponseEntity<List<Sinistre>> getByLieu(@RequestParam String q) {
        return ResponseEntity.ok(sinistreService.getByLieu(q));
    }
}
