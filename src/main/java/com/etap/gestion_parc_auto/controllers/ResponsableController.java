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

import com.etap.gestion_parc_auto.models.Responsable;
import com.etap.gestion_parc_auto.services.ResponsableService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/responsables")
@RequiredArgsConstructor
public class ResponsableController {

    private final ResponsableService service;

    @PostMapping
    public ResponseEntity<Responsable> create(@Valid @RequestBody Responsable responsable) {
        return ResponseEntity.ok(service.create(responsable));
    }

    @GetMapping
    public ResponseEntity<List<Responsable>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Responsable> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/login/{login}")
    public ResponseEntity<Responsable> getByLogin(@PathVariable String login) {
        return ResponseEntity.ok(service.getByLogin(login));
    }

    @GetMapping("/numTel/{numTel}")
    public ResponseEntity<Responsable> getByNumTel(@PathVariable String numTel) { // ✅ corrigé : Long
        return ResponseEntity.ok(service.getByNumTel(numTel));
    }

    @GetMapping("/nmu/{nmu}")
    public ResponseEntity<Responsable> getByNmu(@PathVariable String nmu) {
        return ResponseEntity.ok(service.getByNmu(nmu));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Responsable> update(@PathVariable Long id, @Valid @RequestBody Responsable responsable) {
        return ResponseEntity.ok(service.update(id, responsable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
