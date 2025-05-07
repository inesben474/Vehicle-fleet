package com.etap.gestion_parc_auto.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.models.VisiteTechnique;
import com.etap.gestion_parc_auto.services.VisiteTechniqueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/visites-techniques")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class VisiteTechniqueController {

    private final VisiteTechniqueService visiteTechniqueService;

    @GetMapping
    public ResponseEntity<List<VisiteTechnique>> getAllVisites() {
        return ResponseEntity.ok(visiteTechniqueService.getAllVisites());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisiteTechnique> getVisiteById(@PathVariable Long id) {
        return ResponseEntity.ok(visiteTechniqueService.getVisiteById(id));
    }

    @PostMapping
    public ResponseEntity<VisiteTechnique> createVisite(@RequestBody VisiteTechnique visite) {
        return ResponseEntity.ok(visiteTechniqueService.createVisite(visite));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VisiteTechnique> updateVisite(@PathVariable Long id, @RequestBody VisiteTechnique visite) {
        return ResponseEntity.ok(visiteTechniqueService.updateVisite(id, visite));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVisite(@PathVariable Long id) {
        visiteTechniqueService.deleteVisite(id);
        return ResponseEntity.noContent().build();
    }

    // 🔵 Recherches spécifiques
    @GetMapping("/search/immatriculation")
    public ResponseEntity<List<VisiteTechnique>> searchByImmatriculation(@RequestParam String immatriculation) {
        return ResponseEntity.ok(visiteTechniqueService.searchByImmatriculation(immatriculation));
    }

    @GetMapping("/search/date")
    public ResponseEntity<List<VisiteTechnique>> searchByDateVisite(
        @RequestParam("date") @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate dateVisite) {
        return ResponseEntity.ok(visiteTechniqueService.searchByDateVisite(dateVisite));
    }
    

    @GetMapping("/search/resultat")
    public ResponseEntity<List<VisiteTechnique>> searchByResultat(@RequestParam String resultat) {
        return ResponseEntity.ok(visiteTechniqueService.searchByResultat(resultat));
    }
}
