package com.etap.gestion_parc_auto.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Administrateur;
import com.etap.gestion_parc_auto.repositories.AdministrateurRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdministrateurService {

    private final AdministrateurRepository repository;

    public Administrateur create(Administrateur admin) {
        return repository.save(admin);
    }

    public List<Administrateur> getAll() {
        return repository.findAll();
    }

    public Administrateur getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrateur non trouvé"));
    }

    public Administrateur getByLogin(String login) {
        return repository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Administrateur introuvable par login"));
    }

    public Administrateur getByNumTel(String numTel) {
        return repository.findByNumTel(numTel)
                .orElseThrow(() -> new RuntimeException("Administrateur introuvable par téléphone"));
    }

    public Administrateur update(Long id, Administrateur updated) {
        Administrateur admin = getById(id);
        admin.setNom(updated.getNom());
        admin.setPrenom(updated.getPrenom());
        admin.setLogin(updated.getLogin());
        admin.setMotDePasse(updated.getMotDePasse());
        admin.setNumTel(updated.getNumTel());
        admin.setRole(updated.getRole());
        return repository.save(admin);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
