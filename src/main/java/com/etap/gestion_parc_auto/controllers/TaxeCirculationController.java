package com.etap.gestion_parc_auto.controllers;

import java.util.List;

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

import com.etap.gestion_parc_auto.models.TaxeCirculation;
import com.etap.gestion_parc_auto.services.TaxeCirculationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/taxes-circulation")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200") // autoriser l'accès depuis Angular
public class TaxeCirculationController {

    private final TaxeCirculationService taxeCirculationService;

    @GetMapping
    public ResponseEntity<List<TaxeCirculation>> getAllTaxes() {
        return ResponseEntity.ok(taxeCirculationService.getAllTaxes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaxeCirculation> getTaxeById(@PathVariable Long id) {
        return ResponseEntity.ok(taxeCirculationService.getTaxeById(id));
    }

    @PostMapping
    public ResponseEntity<TaxeCirculation> createTaxe(@RequestBody TaxeCirculation taxe) {
        return ResponseEntity.ok(taxeCirculationService.createTaxe(taxe));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaxeCirculation> updateTaxe(@PathVariable Long id, @RequestBody TaxeCirculation taxe) {
        return ResponseEntity.ok(taxeCirculationService.updateTaxe(id, taxe));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaxe(@PathVariable Long id) {
        taxeCirculationService.deleteTaxe(id);
        return ResponseEntity.noContent().build();
    }

    // 🔵 Recherche spécifique

    @GetMapping("/search/immatriculation")
    public ResponseEntity<List<TaxeCirculation>> searchByVehiculeImmatriculation(@RequestParam String immatriculation) {
        return ResponseEntity.ok(taxeCirculationService.searchByVehiculeImmatriculation(immatriculation));
    }

    @GetMapping("/search/periode")
    public ResponseEntity<List<TaxeCirculation>> searchByPeriode(@RequestParam String periode) {
        return ResponseEntity.ok(taxeCirculationService.searchByPeriode(periode));
    }

    @GetMapping("/search/montant")
    public ResponseEntity<List<TaxeCirculation>> searchByMontant(@RequestParam Double montant) {
        return ResponseEntity.ok(taxeCirculationService.searchByMontant(montant));
    }

    @GetMapping("/search/datePaiement")
    public ResponseEntity<List<TaxeCirculation>> searchByDatePaiement(@RequestParam String datePaiement) {
        return ResponseEntity.ok(taxeCirculationService.searchByDatePaiement(datePaiement));
    }

}
