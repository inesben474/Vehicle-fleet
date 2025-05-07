package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.TaxeCirculation;
import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.repositories.TaxeCirculationRepository;
import com.etap.gestion_parc_auto.repositories.VehiculeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaxeCirculationService {

    private final TaxeCirculationRepository taxeCirculationRepository;
    private final VehiculeRepository vehiculeRepository; // ✨ Ajouté pour charger le véhicule complet

    public TaxeCirculation createTaxe(TaxeCirculation taxeCirculation) {
        Long vehiculeId = taxeCirculation.getVehicule().getId();
        Vehicule vehiculeComplet = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé"));

        taxeCirculation.setVehicule(vehiculeComplet); // 🛠 Injecter le véhicule complet
        return taxeCirculationRepository.save(taxeCirculation);
    }

    public List<TaxeCirculation> getAllTaxes() {
        return taxeCirculationRepository.findAll();
    }

    public TaxeCirculation getTaxeById(Long id) {
        return taxeCirculationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Taxe de circulation non trouvée avec l'ID : " + id));
    }

    public TaxeCirculation updateTaxe(Long id, TaxeCirculation taxe) {
        TaxeCirculation existingTaxe = getTaxeById(id);
        existingTaxe.setDatePaiement(taxe.getDatePaiement());
        existingTaxe.setMontant(taxe.getMontant());
        existingTaxe.setPeriode(taxe.getPeriode());
        existingTaxe.setVehicule(taxe.getVehicule());
        return taxeCirculationRepository.save(existingTaxe);
    }

    public void deleteTaxe(Long id) {
        taxeCirculationRepository.deleteById(id);
    }

    // 🔵 Recherche spécifique
    public List<TaxeCirculation> searchByVehiculeImmatriculation(String immatriculation) {
        return taxeCirculationRepository.findByVehiculeImmatriculationContainingIgnoreCase(immatriculation);
    }

    public List<TaxeCirculation> searchByPeriode(String periode) {
        return taxeCirculationRepository.findByPeriode(periode);
    }

    public List<TaxeCirculation> searchByMontant(Double montant) {
        return taxeCirculationRepository.findByMontant(montant);
    }

    public List<TaxeCirculation> searchByDatePaiement(String datePaiement) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // ✅ corriger ici
        LocalDate date = LocalDate.parse(datePaiement, formatter);
        return taxeCirculationRepository.findByDatePaiement(date);
    }
    
    
}
