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

import com.etap.gestion_parc_auto.models.Administrateur;
import com.etap.gestion_parc_auto.services.AdministrateurService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/administrateurs")
@RequiredArgsConstructor
public class AdministrateurController {

    private final AdministrateurService service;

    @PostMapping
    public ResponseEntity<Administrateur> create(@Valid @RequestBody Administrateur admin) {
        return ResponseEntity.ok(service.create(admin));
    }

    @GetMapping
    public ResponseEntity<List<Administrateur>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administrateur> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/login/{login}")
    public ResponseEntity<Administrateur> getByLogin(@PathVariable String login) {
        return ResponseEntity.ok(service.getByLogin(login));
    }

    @GetMapping("/numTel/{numTel}")
    public ResponseEntity<Administrateur> getByNumTel(@PathVariable String numTel) {
        return ResponseEntity.ok(service.getByNumTel(numTel));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Administrateur> update(@PathVariable Long id, @Valid @RequestBody Administrateur admin) {
        return ResponseEntity.ok(service.update(id, admin));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
