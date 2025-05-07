package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Alerte;
import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.ContratAssurance;
import com.etap.gestion_parc_auto.models.TaxeCirculation;
import com.etap.gestion_parc_auto.models.Utilisateur;
import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.VisiteTechnique;
import com.etap.gestion_parc_auto.models.enums.TypeAlerte;
import com.etap.gestion_parc_auto.models.enums.TypeMaintenance;
import com.etap.gestion_parc_auto.repositories.AlerteRepository;
import com.etap.gestion_parc_auto.repositories.ContratAssuranceRepository;
import com.etap.gestion_parc_auto.repositories.MaintenanceRepository;
import com.etap.gestion_parc_auto.repositories.TaxeCirculationRepository;
import com.etap.gestion_parc_auto.repositories.UtilisateurRepository;
import com.etap.gestion_parc_auto.repositories.VehiculeRepository;
import com.etap.gestion_parc_auto.repositories.VisiteTechniqueRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlerteAutomatiqueService {

    private final ContratAssuranceRepository contratRepo;
    private final AlerteRepository alerteRepo;
    private final UtilisateurRepository utilisateurRepository;
    private final VisiteTechniqueRepository visiteRepo;
    private final TaxeCirculationRepository taxeCirculationRepository;
    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;



    public void genererAlertesExpirationAssurance() {
        LocalDate aujourdHui = LocalDate.now();
        LocalDate limite = aujourdHui.plusDays(15);

        List<ContratAssurance> contrats = contratRepo.findByDateFinBetween(aujourdHui, limite);

        // Récupération de l'utilisateur système (admin@etap.tn)
        Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);

        for (ContratAssurance contrat : contrats) {
            boolean dejaAlerte = alerteRepo.existsByDescriptionContainingAndVehiculeId(
                "Expiration contrat assurance", contrat.getVehicule().getId());

            if (!dejaAlerte) {
                Alerte alerte = new Alerte();
                alerte.setType(TypeAlerte.AUTOMATIQUE);
                alerte.setDateAlerte(LocalDateTime.now());
                alerte.setDescription("Expiration contrat assurance prévue le " + contrat.getDateFin());
                alerte.setVehicule(contrat.getVehicule());
                alerte.setCreePar(systemUser); // 👈 Ajout automatique du créateur
                alerteRepo.save(alerte);
            }
        }
    }

    public void genererAlertesContratsExpirés() {
        LocalDate aujourdHui = LocalDate.now();
    
        List<ContratAssurance> contratsExpirés = contratRepo.findByDateFinBefore(aujourdHui);
    
        Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);
    
        for (ContratAssurance contrat : contratsExpirés) {
            boolean dejaAlerte = alerteRepo.existsByDescriptionContainingAndVehiculeId(
                "Contrat assurance expiré", contrat.getVehicule().getId());
    
            if (!dejaAlerte) {
                Alerte alerte = new Alerte();
                alerte.setType(TypeAlerte.AUTOMATIQUE);
                alerte.setDateAlerte(LocalDateTime.now());
                alerte.setDescription("Contrat assurance expiré depuis le " + contrat.getDateFin());
                alerte.setVehicule(contrat.getVehicule());
                alerte.setCreePar(systemUser);
                alerteRepo.save(alerte);
            }
        }
    }

    public void genererAlertesVisiteTechniqueProchaine() {
        LocalDate aujourdHui = LocalDate.now();
        LocalDate limite = aujourdHui.plusDays(15);
    
        List<VisiteTechnique> visites = visiteRepo.findByDateExpirationBetween(aujourdHui, limite);
        Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);
    
        for (VisiteTechnique visite : visites) {
            boolean dejaAlerte = alerteRepo.existsByDescriptionContainingAndVehiculeId(
                "Expiration visite technique", visite.getVehicule().getId());
    
            if (!dejaAlerte) {
                Alerte alerte = new Alerte();
                alerte.setType(TypeAlerte.AUTOMATIQUE);
                alerte.setDateAlerte(LocalDateTime.now());
                alerte.setDescription("Expiration visite technique prévue le " + visite.getDateExpiration());
                alerte.setVehicule(visite.getVehicule());
                alerte.setCreePar(systemUser);
                alerteRepo.save(alerte);
            }
        }
    }
    


    public void genererAlertesVisiteTechniqueExpirée() {
        LocalDate aujourdHui = LocalDate.now();
    
        List<VisiteTechnique> visitesExpirées = visiteRepo.findByDateExpirationBefore(aujourdHui);
        Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);
    
        for (VisiteTechnique visite : visitesExpirées) {
            boolean dejaAlerte = alerteRepo.existsByDescriptionContainingAndVehiculeId(
                "Visite technique expirée", visite.getVehicule().getId());
    
            if (!dejaAlerte) {
                Alerte alerte = new Alerte();
                alerte.setType(TypeAlerte.AUTOMATIQUE);
                alerte.setDateAlerte(LocalDateTime.now());
                alerte.setDescription("Visite technique expirée depuis le " + visite.getDateExpiration());
                alerte.setVehicule(visite.getVehicule());
                alerte.setCreePar(systemUser);
                alerteRepo.save(alerte);
            }
        }
    }


    public void genererAlertesTaxesCirculationExpirées() {
    LocalDate aujourdHui = LocalDate.now();
    List<TaxeCirculation> taxesExpirées = taxeCirculationRepository.findByDateFinBefore(aujourdHui);
    Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);

    for (TaxeCirculation taxe : taxesExpirées) {
        boolean dejaAlerte = alerteRepo.existsByDescriptionContainingAndVehiculeId(
            "Taxe de circulation expirée", taxe.getVehicule().getId());

        if (!dejaAlerte) {
            Alerte alerte = new Alerte();
            alerte.setType(TypeAlerte.AUTOMATIQUE);
            alerte.setDateAlerte(LocalDateTime.now());
            alerte.setDescription("Taxe de circulation expirée depuis le " + taxe.getDateFin());
            alerte.setVehicule(taxe.getVehicule());
            alerte.setCreePar(systemUser);
            alerteRepo.save(alerte);
        }
    }
}

public void genererAlertesTaxesCirculationProchaines() {
    LocalDate aujourdHui = LocalDate.now();
    LocalDate limite = aujourdHui.plusDays(15);
    List<TaxeCirculation> taxesAlerte = taxeCirculationRepository.findByDateFinBetween(aujourdHui, limite);
    Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);

    for (TaxeCirculation taxe : taxesAlerte) {
        boolean dejaAlerte = alerteRepo.existsByDescriptionContainingAndVehiculeId(
            "Expiration taxe de circulation", taxe.getVehicule().getId());

        if (!dejaAlerte) {
            Alerte alerte = new Alerte();
            alerte.setType(TypeAlerte.AUTOMATIQUE);
            alerte.setDateAlerte(LocalDateTime.now());
            alerte.setDescription("Expiration taxe de circulation prévue le " + taxe.getDateFin());
            alerte.setVehicule(taxe.getVehicule());
            alerte.setCreePar(systemUser);
            alerteRepo.save(alerte);
        }
    }
}


public void genererAlertesMaintenanceProche() {
    Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);
    LocalDate aujourdHui = LocalDate.now();
    List<Vehicule> tousLesVehicules = vehiculeRepository.findAll();

    for (Vehicule vehicule : tousLesVehicules) {
        maintenanceRepository
            .findTopByVehiculeIdAndTypeMaintenanceOrderByDateMaintenanceDesc(vehicule.getId(), TypeMaintenance.PREVENTIVE)
            .ifPresent(derniereMaintenance -> {
                LocalDate prochaineMaintenance = derniereMaintenance.getDateMaintenance().plusMonths(6);
                boolean procheLimite = aujourdHui.isAfter(prochaineMaintenance.minusDays(15));

                if (procheLimite && !alerteRepo.existsByDescriptionContainingAndVehiculeId(
                        "Maintenance préventive à planifier", vehicule.getId())) {

                    Alerte alerte = new Alerte();
                    alerte.setType(TypeAlerte.AUTOMATIQUE);
                    alerte.setDateAlerte(LocalDateTime.now());
                    alerte.setDescription("Maintenance préventive à planifier. Dernière : " + derniereMaintenance.getDateMaintenance());
                    alerte.setVehicule(vehicule);
                    alerte.setCreePar(systemUser);
                    alerteRepo.save(alerte);
                }
            });
    }
}

public void genererAlertesPremiereMaintenance() {
    Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);
    List<Vehicule> tousLesVehicules = vehiculeRepository.findAll();

    for (Vehicule vehicule : tousLesVehicules) {
        boolean aucuneMaintenance = maintenanceRepository
            .findTopByVehiculeIdAndTypeMaintenanceOrderByDateMaintenanceDesc(vehicule.getId(), TypeMaintenance.PREVENTIVE)
            .isEmpty();

        if (aucuneMaintenance && !alerteRepo.existsByDescriptionContainingAndVehiculeId(
                "Première maintenance préventive à planifier", vehicule.getId())) {

            Alerte alerte = new Alerte();
            alerte.setType(TypeAlerte.AUTOMATIQUE);
            alerte.setDateAlerte(LocalDateTime.now());
            alerte.setDescription("Première maintenance préventive à planifier pour le véhicule.");
            alerte.setVehicule(vehicule);
            alerte.setCreePar(systemUser);
            alerteRepo.save(alerte);
        }
    }
}

public void genererAlertesPermisProches() {
    LocalDate aujourdHui = LocalDate.now();
    LocalDate limite = aujourdHui.plusDays(15);

    Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);
    List<Chauffeur> chauffeurs = chauffeurRepository.findByDateExpirationPermisBetween(aujourdHui, limite);

    for (Chauffeur c : chauffeurs) {
        if (!alerteRepo.existsByDescriptionContainingAndChauffeursId("Permis proche d’expiration", c.getId())) {
            Alerte alerte = new Alerte();
            alerte.setType(TypeAlerte.AUTOMATIQUE);
            alerte.setDateAlerte(LocalDateTime.now());
            alerte.setDescription("Permis proche d’expiration : " + c.getDateExpirationPermis());
            alerte.getChauffeurs().add(c); // Many-to-many
            alerte.setCreePar(systemUser);
            alerteRepo.save(alerte);
        }
    }
}

public void genererAlertesPermisExpirés() {
    LocalDate aujourdHui = LocalDate.now();

    Utilisateur systemUser = utilisateurRepository.findByLogin("admin@etap.tn").orElse(null);
    List<Chauffeur> chauffeurs = chauffeurRepository.findByDateExpirationPermisBefore(aujourdHui);

    for (Chauffeur c : chauffeurs) {
        if (!alerteRepo.existsByDescriptionContainingAndChauffeursId("Permis expiré", c.getId())) {
            Alerte alerte = new Alerte();
            alerte.setType(TypeAlerte.AUTOMATIQUE);
            alerte.setDateAlerte(LocalDateTime.now());
            alerte.setDescription("Permis expiré depuis le : " + c.getDateExpirationPermis());
            alerte.getChauffeurs().add(c); // Many-to-many
            alerte.setCreePar(systemUser);
            alerteRepo.save(alerte);
        }
    }
}



@Scheduled(cron = "0 * * * * *") // chaque jour à 7h00
public void verifierAlertesQuotidiennes() {
    genererAlertesExpirationAssurance();
    genererAlertesContratsExpirés();
    genererAlertesVisiteTechniqueProchaine();
    genererAlertesVisiteTechniqueExpirée();
    genererAlertesTaxesCirculationExpirées();
    genererAlertesTaxesCirculationProchaines();
    genererAlertesMaintenanceProche();
    genererAlertesPremiereMaintenance();
    genererAlertesPermisExpirés(); // 🚨 Permis déjà expirés
    genererAlertesPermisProches(); // ⏳ Permis expirant dans 15 jours
    System.out.println("[AUTO] Vérification quotidienne des alertes exécutée !");
}
    
}
