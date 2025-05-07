package com.etap.gestion_parc_auto.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.enums.EtatVehicule;
import com.etap.gestion_parc_auto.models.enums.Marque;
import com.etap.gestion_parc_auto.models.enums.Modele;
import com.etap.gestion_parc_auto.models.enums.TypeCarburant;
import com.etap.gestion_parc_auto.models.enums.TypeVehicule;
import com.etap.gestion_parc_auto.repositories.VehiculeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehiculeService {

    private final VehiculeRepository vehiculeRepository;

    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    public Vehicule updateVehicule(Long id, Vehicule vehiculeDetails) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec id : " + id));

        vehicule.setImmatriculation(vehiculeDetails.getImmatriculation());
        vehicule.setMarque(vehiculeDetails.getMarque());
        vehicule.setModele(vehiculeDetails.getModele());
        vehicule.setTypeCarburant(vehiculeDetails.getTypeCarburant());
        vehicule.setKilometrageActuel(vehiculeDetails.getKilometrageActuel());
        vehicule.setDateMiseEnCirculation(vehiculeDetails.getDateMiseEnCirculation());
        vehicule.setTypeVehicule(vehiculeDetails.getTypeVehicule());
        vehicule.setEtat(vehiculeDetails.getEtat());
        vehicule.setConsommationLitrePar100Km(vehiculeDetails.getConsommationLitrePar100Km());

        return vehiculeRepository.save(vehicule);
    }

    public void deleteVehicule(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec id : " + id));
        vehiculeRepository.delete(vehicule);
    }

    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    public Optional<Vehicule> getVehiculeByImmatriculation(String immatriculation) {
        return vehiculeRepository.findByImmatriculation(immatriculation);
    }

    public List<Vehicule> searchByMarque(Marque marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    public List<Vehicule> searchByModele(Modele modele) {
        return vehiculeRepository.findByModele(modele);
    }

    public List<Vehicule> searchByTypeCarburant(TypeCarburant typeCarburant) {
        return vehiculeRepository.findByTypeCarburant(typeCarburant);
    }

    public List<Vehicule> searchByTypeVehicule(TypeVehicule typeVehicule) {
        return vehiculeRepository.findByTypeVehicule(typeVehicule);
    }

    public List<Vehicule> searchByEtat(EtatVehicule etat) {
        return vehiculeRepository.findByEtat(etat);
    }
}
