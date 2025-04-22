package com.etap.gestion_parc_auto.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.models.Utilisateur;
import com.etap.gestion_parc_auto.models.enums.Role;
import com.etap.gestion_parc_auto.services.UtilisateurService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService service;

    // ✅ Ajouter un utilisateur selon le rôle
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Map<String, Object> payload) {
        Utilisateur utilisateur = service.createUtilisateurFromRole(payload);
        return ResponseEntity.ok(Map.of(
            "message", "✅ Utilisateur ajouté avec succès",
            "utilisateur", utilisateur
        ));
    }
    

    // ✅ Modifier un utilisateur (y compris changer de rôle)
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        Utilisateur updated = service.updateUtilisateur(id, payload);
        return ResponseEntity.ok(Map.of(
            "message", "✅ Utilisateur mis à jour avec succès",
            "utilisateur", updated
        ));
    }
    

    // ✅ Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(Map.of(
            "message", "🗑️ Utilisateur supprimé avec succès"
        ));
    }
    

    // ✅ Récupérer tous les utilisateurs
    @GetMapping
    public ResponseEntity<List<Utilisateur>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // ✅ Récupérer un utilisateur par ID
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // ✅ Récupérer par login
    @GetMapping("/login/{login}")
    public ResponseEntity<Utilisateur> getByLogin(@PathVariable String login) {
        return ResponseEntity.ok(service.getByLogin(login));
    }

    // ✅ Récupérer par numéro de téléphone
    @GetMapping("/numTel/{numTel}")
    public ResponseEntity<Utilisateur> getByNumTel(@PathVariable String numTel) {
        return ResponseEntity.ok(service.getByNumTel(numTel));
    }

    // ✅ Récupérer par rôle
    @GetMapping("/role/{role}")
    public ResponseEntity<List<Utilisateur>> getByRole(@PathVariable Role role) {
        return ResponseEntity.ok(service.getByRole(role));
    }

    // ✅ Récupérer par nom
    @GetMapping("/nom/{nom}")
    public ResponseEntity<List<Utilisateur>> getByNom(@PathVariable String nom) {
        return ResponseEntity.ok(service.getByNom(nom));
    }

    // ✅ Récupérer par prénom
    @GetMapping("/prenom/{prenom}")
    public ResponseEntity<List<Utilisateur>> getByPrenom(@PathVariable String prenom) {
        return ResponseEntity.ok(service.getByPrenom(prenom));
    }
}
