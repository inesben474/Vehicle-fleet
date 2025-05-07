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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.models.Fournisseur;
import com.etap.gestion_parc_auto.models.enums.TypeFournisseur;
import com.etap.gestion_parc_auto.services.FournisseurService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/fournisseurs")
@RequiredArgsConstructor
public class FournisseurController {

    private final FournisseurService fournisseurService;

    @PostMapping
    public ResponseEntity<Fournisseur> ajouter(@Valid @RequestBody Fournisseur fournisseur) {
        return ResponseEntity.ok(fournisseurService.ajouterFournisseur(fournisseur));
    }

    @GetMapping
    public ResponseEntity<List<Fournisseur>> getAll() {
        return ResponseEntity.ok(fournisseurService.getAllFournisseurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fournisseur> getById(@PathVariable Long id) {
        Fournisseur fournisseur = fournisseurService.getFournisseurById(id);
        return fournisseur != null ? ResponseEntity.ok(fournisseur) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fournisseur> modifier(@PathVariable Long id, @Valid @RequestBody Fournisseur fournisseur) {
        Fournisseur updated = fournisseurService.modifierFournisseur(id, fournisseur);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        fournisseurService.supprimerFournisseur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Fournisseur>> getByType(@PathVariable TypeFournisseur type) {
        return ResponseEntity.ok(fournisseurService.getFournisseursParType(type));
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<Fournisseur>> recherche(
        @RequestParam(required = false) String nom,
        @RequestParam(required = false) String prenom,
        @RequestParam(required = false) String email,
        @RequestParam(required = false) String telephone,
        @RequestParam(required = false) TypeFournisseur type // <- Enum bien déclaré ici
    ) {
        return ResponseEntity.ok(fournisseurService.rechercher(nom, prenom, email, telephone, type));
    }
    
}
