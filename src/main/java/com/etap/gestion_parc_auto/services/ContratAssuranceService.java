package com.etap.gestion_parc_auto.services;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.ContratAssurance;
import com.etap.gestion_parc_auto.repositories.ContratAssuranceRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContratAssuranceService {

    private final ContratAssuranceRepository contratAssuranceRepository;

    public ContratAssurance createContrat(ContratAssurance contrat) {
        return contratAssuranceRepository.save(contrat);
    }

    public ContratAssurance updateContrat(Long id, ContratAssurance contratDetails) {
        ContratAssurance contrat = contratAssuranceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé avec id : " + id));

        contrat.setNumeroContrat(contratDetails.getNumeroContrat());
        contrat.setDateDebut(contratDetails.getDateDebut());
        contrat.setDateFin(contratDetails.getDateFin());
        contrat.setVehicule(contratDetails.getVehicule());

        return contratAssuranceRepository.save(contrat);
    }

    public void deleteContrat(Long id) {
        contratAssuranceRepository.deleteById(id);
    }

    public List<ContratAssurance> getAllContrats() {
        return contratAssuranceRepository.findAll();
    }

    public Optional<ContratAssurance> getContratById(Long id) {
        return contratAssuranceRepository.findById(id);
    }
}