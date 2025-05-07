package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Mission;
import com.etap.gestion_parc_auto.repositories.MissionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MissionService {

    private final MissionRepository missionRepository;

    public Mission ajouterMission(Mission mission) {
        return missionRepository.save(mission);
    }

    public List<Mission> getAllMissions() {
        return missionRepository.findAll();
    }

    public Mission getMissionById(Long id) {
        return missionRepository.findById(id).orElse(null);
    }

    public void supprimerMission(Long id) {
        missionRepository.deleteById(id);
    }

    public Mission modifierMission(Long id, Mission updated) {
        Mission existant = getMissionById(id);
        if (existant == null) return null;

        existant.setDateDebut(updated.getDateDebut());
        existant.setDateFin(updated.getDateFin());
        existant.setLieuDepart(updated.getLieuDepart());
        existant.setLieuArrivee(updated.getLieuArrivee());
        existant.setDistanceEstimeeKm(updated.getDistanceEstimeeKm());
        existant.setVehicule(updated.getVehicule());
        existant.setChauffeur(updated.getChauffeur());
        existant.setPersonnels(updated.getPersonnels());
        existant.setNombreBons10L(updated.getNombreBons10L());
        existant.setNombreBons5L(updated.getNombreBons5L());

        return missionRepository.save(existant);
    }

public List<Mission> rechercher(String lieuDepart, LocalDate dateDebut, LocalDate dateFin,
                                Long vehiculeId, Long chauffeurId, Boolean terminee) {
    return missionRepository.findAll().stream()
        .filter(m -> lieuDepart == null || m.getLieuDepart().toLowerCase().contains(lieuDepart.toLowerCase()))
        .filter(m -> dateDebut == null || m.getDateDebut().equals(dateDebut))
        .filter(m -> dateFin == null || m.getDateFin().equals(dateFin))
        .filter(m -> vehiculeId == null || (m.getVehicule() != null && m.getVehicule().getId().equals(vehiculeId)))
        .filter(m -> chauffeurId == null || (m.getChauffeur() != null && m.getChauffeur().getId().equals(chauffeurId)))
        .filter(m -> terminee == null || (terminee == Boolean.TRUE && m.getDateFin().isBefore(LocalDate.now())))
        .toList();
}

}
