package com.etap.gestion_parc_auto.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etap.gestion_parc_auto.models.Vehicule;
import com.etap.gestion_parc_auto.models.enums.EtatVehicule;
import com.etap.gestion_parc_auto.models.enums.Marque;
import com.etap.gestion_parc_auto.models.enums.Modele;
import com.etap.gestion_parc_auto.models.enums.TypeCarburant;
import com.etap.gestion_parc_auto.models.enums.TypeVehicule;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    List<Vehicule> findByMarque(Marque marque);

    List<Vehicule> findByModele(Modele modele);

    List<Vehicule> findByTypeCarburant(TypeCarburant typeCarburant);

    List<Vehicule> findByTypeVehicule(TypeVehicule typeVehicule);

    List<Vehicule> findByEtat(EtatVehicule etat);

    
}
