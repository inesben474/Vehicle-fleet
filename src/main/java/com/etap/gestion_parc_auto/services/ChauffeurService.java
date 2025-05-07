package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.repositories.ChauffeurRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChauffeurService {

    private final ChauffeurRepository repository;
    private final PasswordEncoder passwordEncoder;


    public Chauffeur create(Chauffeur chauffeur) {
        if (chauffeur.getMotDePasse() != null && !chauffeur.getMotDePasse().isBlank()) {
            chauffeur.setMotDePasse(passwordEncoder.encode(chauffeur.getMotDePasse()));
            chauffeur.setInscriptionComplete(true);
        } else {
            chauffeur.setMotDePasse(null);
            chauffeur.setInscriptionComplete(false);
        }
        return repository.save(chauffeur);
    }
    

    public List<Chauffeur> getAll() {
        return repository.findAll();
    }

    public Chauffeur getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chauffeur non trouvé"));
    }

    public Chauffeur getByLogin(String login) {
        return repository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Chauffeur introuvable par login"));
    }

    public Chauffeur getByNumTel(String numTel) {
        return repository.findByNumTel(numTel)
                .orElseThrow(() -> new RuntimeException("Chauffeur introuvable par téléphone"));
    }

    public Chauffeur getByNmu(String nmu) {
        return repository.findByNmu(nmu)
                .orElseThrow(() -> new RuntimeException("Chauffeur introuvable avec ce NMU"));
    }

    public Chauffeur getByNumeroPermis(String numeroPermis) {
        return repository.findByNumeroPermis(numeroPermis)
                .orElseThrow(() -> new RuntimeException("Chauffeur introuvable avec ce numéro de permis"));
    }

    public List<Chauffeur> getByDateExpirationPermis(LocalDate date) {
        return repository.findByDateExpirationPermis(date);
    }

    public Chauffeur update(Long id, Chauffeur updated) {
        Chauffeur chauffeur = getById(id);
        chauffeur.setNom(updated.getNom());
        chauffeur.setPrenom(updated.getPrenom());
        chauffeur.setLogin(updated.getLogin());
        chauffeur.setMotDePasse(updated.getMotDePasse());
        chauffeur.setNumTel(updated.getNumTel());
        chauffeur.setRole(updated.getRole());
        chauffeur.setNmu(updated.getNmu());
        chauffeur.setNumeroPermis(updated.getNumeroPermis());
        chauffeur.setDateExpirationPermis(updated.getDateExpirationPermis());
        return repository.save(chauffeur);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
