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

import com.etap.gestion_parc_auto.models.Personnel;
import com.etap.gestion_parc_auto.models.enums.TypePersonnel;
import com.etap.gestion_parc_auto.services.PersonnelService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/personnels")
@RequiredArgsConstructor
public class PersonnelController {

    private final PersonnelService service;

    @PostMapping
    public ResponseEntity<Personnel> create(@Valid @RequestBody Personnel personnel) {
        return ResponseEntity.ok(service.create(personnel));
    }

    @GetMapping
    public ResponseEntity<List<Personnel>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Personnel> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/login/{login}")
    public ResponseEntity<Personnel> getByLogin(@PathVariable String login) {
        return ResponseEntity.ok(service.getByLogin(login));
    }

    @GetMapping("/numTel/{numTel}")
    public ResponseEntity<Personnel> getByNumTel(@PathVariable String numTel) {
        return ResponseEntity.ok(service.getByNumTel(numTel));
    }

    @GetMapping("/type/{typePersonnel}")
    public ResponseEntity<List<Personnel>> getByTypePersonnel(@PathVariable TypePersonnel typePersonnel) {
        return ResponseEntity.ok(service.getByTypePersonnel(typePersonnel));
    }

    @GetMapping("/nmu/{nmu}")
    public ResponseEntity<Personnel> getByNmu(@PathVariable String nmu) {
        return ResponseEntity.ok(service.getByNmu(nmu));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Personnel> update(@PathVariable Long id, @Valid @RequestBody Personnel personnel) {
        return ResponseEntity.ok(service.update(id, personnel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
