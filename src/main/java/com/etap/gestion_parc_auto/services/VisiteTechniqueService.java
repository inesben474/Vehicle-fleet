package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.VisiteTechnique;
import com.etap.gestion_parc_auto.repositories.VehiculeRepository;
import com.etap.gestion_parc_auto.repositories.VisiteTechniqueRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VisiteTechniqueService {

    private final VisiteTechniqueRepository visiteTechniqueRepository;
    private final VehiculeRepository vehiculeRepository;

    public List<VisiteTechnique> getAllVisites() {
        return visiteTechniqueRepository.findAll();
    }

    public VisiteTechnique getVisiteById(Long id) {
        return visiteTechniqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visite technique non trouvée avec ID : " + id));
    }

    public VisiteTechnique createVisite(VisiteTechnique visite) {
        Long vehiculeId = visite.getVehicule().getId();
        Vehicule vehiculeComplet = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé"));
        visite.setVehicule(vehiculeComplet);
        return visiteTechniqueRepository.save(visite);
    }

    public VisiteTechnique updateVisite(Long id, VisiteTechnique visite) {
        VisiteTechnique existing = getVisiteById(id);
        existing.setDateVisite(visite.getDateVisite());
        existing.setResultat(visite.getResultat());
        existing.setRemarques(visite.getRemarques());
        existing.setVehicule(visite.getVehicule());
        return visiteTechniqueRepository.save(existing);
    }

    public void deleteVisite(Long id) {
        visiteTechniqueRepository.deleteById(id);
    }

    // 🔵 Fonctions de recherche
    public List<VisiteTechnique> searchByImmatriculation(String immatriculation) {
        return visiteTechniqueRepository.findByVehiculeImmatriculationContainingIgnoreCase(immatriculation);
    }

    public List<VisiteTechnique> searchByDateVisite(LocalDate dateVisite) {
        return visiteTechniqueRepository.findByDateVisite(dateVisite);
    }

    public List<VisiteTechnique> searchByResultat(String resultat) {
        return visiteTechniqueRepository.findByResultatContainingIgnoreCase(resultat);
    }
}
