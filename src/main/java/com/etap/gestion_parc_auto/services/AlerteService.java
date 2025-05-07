package com.etap.gestion_parc_auto.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Alerte;
import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.Mission;
import com.etap.gestion_parc_auto.models.Personnel;
import com.etap.gestion_parc_auto.models.Utilisateur;
import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.enums.TypeAlerte;
import com.etap.gestion_parc_auto.repositories.AlerteRepository;
import com.etap.gestion_parc_auto.repositories.ChauffeurRepository;
import com.etap.gestion_parc_auto.repositories.PersonnelRepository;
import com.etap.gestion_parc_auto.repositories.UtilisateurRepository;
import com.etap.gestion_parc_auto.repositories.VehiculeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlerteService {

    private final AlerteRepository alerteRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ChauffeurRepository chauffeurRepository;
    private final PersonnelRepository personnelRepository;
    private final UtilisateurRepository utilisateurRepository;

    public Alerte create(Alerte alerte) {
        if (alerte.getVehicule() != null && alerte.getVehicule().getId() != null) {
            Vehicule vehicule = vehiculeRepository.findById(alerte.getVehicule().getId())
                    .orElseThrow(() -> new RuntimeException("Véhicule introuvable"));
            alerte.setVehicule(vehicule);
        }

        if (alerte.getChauffeurs() != null) {
            List<Chauffeur> chauffeurs = alerte.getChauffeurs().stream()
                    .map(c -> chauffeurRepository.findById(c.getId())
                            .orElseThrow(() -> new RuntimeException("Chauffeur introuvable avec ID: " + c.getId())))
                    .collect(Collectors.toList());
            alerte.setChauffeurs(chauffeurs);
        }

        if (alerte.getPersonnels() != null) {
            List<Personnel> personnels = alerte.getPersonnels().stream()
                    .map(p -> personnelRepository.findById(p.getId())
                            .orElseThrow(() -> new RuntimeException("Personnel introuvable avec ID: " + p.getId())))
                    .collect(Collectors.toList());
            alerte.setPersonnels(personnels);
        }

        if (alerte.getCreePar() != null && alerte.getCreePar().getId() != null) {
            Utilisateur auteur = utilisateurRepository.findById(alerte.getCreePar().getId())
                    .orElseThrow(() -> new RuntimeException("Auteur introuvable"));
            alerte.setCreePar(auteur);
        }

        return alerteRepository.save(alerte);
    }

    public Alerte update(Long id, Alerte alerte) {
        alerte.setId(id);
        return create(alerte);
    }

    public void delete(Long id) {
        alerteRepository.deleteById(id);
    }

    public Alerte getById(Long id) {
        return alerteRepository.findById(id).orElse(null);
    }

    public List<Alerte> getAll() {
        return alerteRepository.findAll();
    }

    public List<Alerte> findByVehicule(Vehicule vehicule) {
        return alerteRepository.findByVehicule(vehicule);
    }

    public List<Alerte> findByChauffeur(Chauffeur chauffeur) {
        return alerteRepository.findByChauffeursContaining(chauffeur);
    }

    public List<Alerte> findByPersonnel(Personnel personnel) {
        return alerteRepository.findByPersonnelsContaining(personnel);
    }

    public List<Alerte> findByMission(Mission mission) {
        return alerteRepository.findByMission(mission);
    }

    public List<Alerte> findByType(TypeAlerte type) {
        return alerteRepository.findByType(type);
    }

    public List<Alerte> findByDateBetween(LocalDateTime debut, LocalDateTime fin) {
        return alerteRepository.findByDateAlerteBetween(debut, fin);
    }
}
