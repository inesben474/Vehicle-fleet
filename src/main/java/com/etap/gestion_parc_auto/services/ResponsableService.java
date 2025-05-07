package com.etap.gestion_parc_auto.services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Responsable;
import com.etap.gestion_parc_auto.repositories.ResponsableRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResponsableService {

    private final ResponsableRepository repository;
    private final PasswordEncoder passwordEncoder;

    public Responsable create(Responsable responsable) {
        if (responsable.getMotDePasse() != null && !responsable.getMotDePasse().isBlank()) {
            responsable.setMotDePasse(passwordEncoder.encode(responsable.getMotDePasse()));
            responsable.setInscriptionComplete(true);
        } else {
            responsable.setMotDePasse(null);
            responsable.setInscriptionComplete(false);
        }
        return repository.save(responsable);
    }
    

    public List<Responsable> getAll() {
        return repository.findAll();
    }

    public Responsable getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Responsable non trouvé"));
    }

        public Responsable getByNmu(String nmu) {
        return repository.findByNmu(nmu)
                .orElseThrow(() -> new RuntimeException("Responsable introuvable avec ce NMU"));
    }

    public Responsable getByLogin(String login) {
        return repository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Responsable introuvable par login"));
    }

    public Responsable getByNumTel(String numTel) { // ✅ corrigé : Long
        return repository.findByNumTel(numTel)
                .orElseThrow(() -> new RuntimeException("Responsable introuvable par numéro"));
    }

    public Responsable update(Long id, Responsable updated) {
        Responsable responsable = getById(id);
        responsable.setNom(updated.getNom());
        responsable.setPrenom(updated.getPrenom());
        responsable.setLogin(updated.getLogin());
        responsable.setMotDePasse(updated.getMotDePasse());
        responsable.setNumTel(updated.getNumTel());
        responsable.setRole(updated.getRole());
        return repository.save(responsable);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
