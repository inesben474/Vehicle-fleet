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

import com.etap.gestion_parc_auto.models.ContratAssurance;
import com.etap.gestion_parc_auto.services.ContratAssuranceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/contrats-assurance")
@RequiredArgsConstructor
public class ContratAssuranceController {

    private final ContratAssuranceService contratAssuranceService;

    @PostMapping
    public ResponseEntity<ContratAssurance> createContrat(@Valid @RequestBody ContratAssurance contrat) {
        return ResponseEntity.ok(contratAssuranceService.createContrat(contrat));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContratAssurance> updateContrat(@PathVariable Long id, @Valid @RequestBody ContratAssurance contrat) {
        return ResponseEntity.ok(contratAssuranceService.updateContrat(id, contrat));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContrat(@PathVariable Long id) {
        contratAssuranceService.deleteContrat(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ContratAssurance>> getAllContrats() {
        return ResponseEntity.ok(contratAssuranceService.getAllContrats());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratAssurance> getContratById(@PathVariable Long id) {
        return contratAssuranceService.getContratById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}