package com.etap.gestion_parc_auto.controllers;

import java.time.LocalDate;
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
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.services.ChauffeurService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chauffeurs")
@RequiredArgsConstructor
public class ChauffeurController {

    private final ChauffeurService service;

    @PostMapping
    public ResponseEntity<Chauffeur> create(@Valid @RequestBody Chauffeur chauffeur) {
        return ResponseEntity.ok(service.create(chauffeur));
    }

    @GetMapping
    public ResponseEntity<List<Chauffeur>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chauffeur> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/login/{login}")
    public ResponseEntity<Chauffeur> getByLogin(@PathVariable String login) {
        return ResponseEntity.ok(service.getByLogin(login));
    }

    @GetMapping("/numTel/{numTel}")
    public ResponseEntity<Chauffeur> getByNumTel(@PathVariable String numTel) {
        return ResponseEntity.ok(service.getByNumTel(numTel));
    }

    @GetMapping("/nmu/{nmu}")
    public ResponseEntity<Chauffeur> getByNmu(@PathVariable String nmu) {
        return ResponseEntity.ok(service.getByNmu(nmu));
    }

    @GetMapping("/numeroPermis/{numeroPermis}")
    public ResponseEntity<Chauffeur> getByNumeroPermis(@PathVariable String numeroPermis) {
        return ResponseEntity.ok(service.getByNumeroPermis(numeroPermis));
    }

    @GetMapping("/expirationPermis/{date}")
    public ResponseEntity<List<Chauffeur>> getByDateExpirationPermis(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(service.getByDateExpirationPermis(date));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chauffeur> update(@PathVariable Long id, @Valid @RequestBody Chauffeur chauffeur) {
        return ResponseEntity.ok(service.update(id, chauffeur));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
