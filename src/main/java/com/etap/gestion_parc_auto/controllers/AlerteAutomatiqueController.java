package com.etap.gestion_parc_auto.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.services.AlerteAutomatiqueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/alertes-automatiques")
@RequiredArgsConstructor
public class AlerteAutomatiqueController {

    private final AlerteAutomatiqueService alerteAutomatiqueService;

    // ✅ Alertes pour les contrats expirant dans 15 jours
    @PostMapping("/verifier-expiration-contrats")
    public ResponseEntity<String> genererAlertesAssurance() {
        alerteAutomatiqueService.genererAlertesExpirationAssurance();
        return ResponseEntity.ok("Alertes générées pour les contrats expirant dans les 15 jours.");
    }

    // ✅ Alertes pour les contrats déjà expirés
    @PostMapping("/verifier-contrats-expirés")
    public ResponseEntity<String> genererAlertesContratsExpirés() {
        alerteAutomatiqueService.genererAlertesContratsExpirés();
        return ResponseEntity.ok("Alertes générées pour les contrats déjà expirés.");
    }

    // ✅ Alertes pour les visites techniques bientôt expirées
    @PostMapping("/verifier-expiration-visites")
    public ResponseEntity<String> genererAlertesVisites() {
        alerteAutomatiqueService.genererAlertesVisiteTechniqueProchaine();
        return ResponseEntity.ok("Alertes générées pour les visites techniques proches de l'expiration.");
    }

    // ✅ Alertes pour les visites techniques déjà expirées
    @PostMapping("/verifier-visites-expirées")
    public ResponseEntity<String> genererAlertesVisitesExpirées() {
        alerteAutomatiqueService.genererAlertesVisiteTechniqueExpirée();
        return ResponseEntity.ok("Alertes générées pour les visites techniques déjà expirées.");
    }

    // ✅ Alertes pour les taxes de circulation bientôt expirées
    @PostMapping("/verifier-expiration-taxes")
    public ResponseEntity<String> genererAlertesTaxesProchaines() {
        alerteAutomatiqueService.genererAlertesTaxesCirculationProchaines();
        return ResponseEntity.ok("Alertes générées pour les taxes de circulation proches de l'expiration.");
    }

    // ✅ Alertes pour les taxes de circulation déjà expirées
    @PostMapping("/verifier-taxes-expirées")
    public ResponseEntity<String> genererAlertesTaxesExpirées() {
        alerteAutomatiqueService.genererAlertesTaxesCirculationExpirées();
        return ResponseEntity.ok("Alertes générées pour les taxes de circulation déjà expirées.");
    }

    // ✅ Alerte pour les maintenances préventives approchant de la date limite
    @PostMapping("/verifier-maintenance-proche")
    public ResponseEntity<String> genererAlertesMaintenanceProche() {
        alerteAutomatiqueService.genererAlertesMaintenanceProche();
        return ResponseEntity.ok("Alertes générées pour les maintenances préventives proches de la limite.");
    }

    // ✅ Alerte pour les véhicules n'ayant jamais eu de maintenance préventive
    @PostMapping("/verifier-premiere-maintenance")
    public ResponseEntity<String> genererAlertesPremiereMaintenance() {
        alerteAutomatiqueService.genererAlertesPremiereMaintenance();
        return ResponseEntity.ok("Alertes générées pour les premières maintenances préventives à planifier.");
    }

    @PostMapping("/verifier-permis-proches")
    public ResponseEntity<String> genererPermisProches() {
        alerteAutomatiqueService.genererAlertesPermisProches();
        return ResponseEntity.ok("Alertes générées pour les permis proches d’expiration.");
    }

    @PostMapping("/verifier-permis-expirés")
    public ResponseEntity<String> genererPermisExpirés() {
        alerteAutomatiqueService.genererAlertesPermisExpirés();
        return ResponseEntity.ok("Alertes générées pour les permis expirés.");
    }

}
