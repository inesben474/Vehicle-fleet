package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.Sinistre;
import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.enums.EtatApresSinistre;
import com.etap.gestion_parc_auto.models.enums.ResponsabiliteSinistre;
import com.etap.gestion_parc_auto.models.enums.TypeSinistre;
import com.etap.gestion_parc_auto.repositories.ChauffeurRepository;
import com.etap.gestion_parc_auto.repositories.SinistreRepository;
import com.etap.gestion_parc_auto.repositories.VehiculeRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SinistreService {

    private final SinistreRepository repository;
    private final VehiculeRepository vehiculeRepository;
    private final ChauffeurRepository chauffeurRepository;

    public Sinistre saveSinistre(Sinistre s) {
        Vehicule vehicule = vehiculeRepository.findById(s.getVehicule().getId())
            .orElseThrow(() -> new RuntimeException("Véhicule introuvable avec l'id : " + s.getVehicule().getId()));
        Chauffeur chauffeur = chauffeurRepository.findById(s.getChauffeur().getId())
            .orElseThrow(() -> new RuntimeException("Chauffeur introuvable avec l'id : " + s.getChauffeur().getId()));

        s.setVehicule(vehicule);
        s.setChauffeur(chauffeur);

        return repository.save(s);
    }

    public List<Sinistre> getAll() {
        return repository.findAll();
    }

    public Optional<Sinistre> getById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Sinistre updateSinistre(Long id, Sinistre newSinistre) {
        Vehicule vehicule = vehiculeRepository.findById(newSinistre.getVehicule().getId())
            .orElseThrow(() -> new RuntimeException("Véhicule introuvable avec l'id : " + newSinistre.getVehicule().getId()));
        Chauffeur chauffeur = chauffeurRepository.findById(newSinistre.getChauffeur().getId())
            .orElseThrow(() -> new RuntimeException("Chauffeur introuvable avec l'id : " + newSinistre.getChauffeur().getId()));

        return repository.findById(id)
            .map(existing -> {
                existing.setLieu(newSinistre.getLieu());
                existing.setDate(newSinistre.getDate());
                existing.setDescription(newSinistre.getDescription());
                existing.setVehicule(vehicule);
                existing.setChauffeur(chauffeur);
                existing.setEtatApresSinistre(newSinistre.getEtatApresSinistre());
                existing.setType(newSinistre.getType());
                existing.setResponsabilite(newSinistre.getResponsabilite());
                return repository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Sinistre non trouvé"));
    }

    public void deleteSinistre(Long id) {
        repository.deleteById(id);
    }

    // Méthodes de recherche

    public List<Sinistre> getByVehiculeId(Long id) {
        return repository.findByVehiculeId(id);
    }

    public List<Sinistre> getByChauffeurId(Long id) {
        return repository.findByChauffeurId(id);
    }

    public List<Sinistre> getByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    public List<Sinistre> getByEtat(EtatApresSinistre etat) {
        return repository.findByEtatApresSinistre(etat);
    }

    public List<Sinistre> getByType(TypeSinistre type) {
        return repository.findByType(type);
    }

    public List<Sinistre> getByResponsabilite(ResponsabiliteSinistre r) {
        return repository.findByResponsabilite(r);
    }

    public List<Sinistre> getByLieu(String lieu) {
        return repository.findByLieuContainingIgnoreCase(lieu);
    }
}
