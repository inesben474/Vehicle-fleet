package com.etap.gestion_parc_auto.services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Personnel;
import com.etap.gestion_parc_auto.models.enums.TypePersonnel;
import com.etap.gestion_parc_auto.repositories.PersonnelRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonnelService {

    private final PersonnelRepository repository;
    private final PasswordEncoder passwordEncoder;

    public Personnel create(Personnel personnel) {
        if (personnel.getMotDePasse() != null && !personnel.getMotDePasse().isBlank()) {
            personnel.setMotDePasse(passwordEncoder.encode(personnel.getMotDePasse()));
            personnel.setInscriptionComplete(true);
        } else {
            personnel.setMotDePasse(null);
            personnel.setInscriptionComplete(false);
        }
        return repository.save(personnel);
    }
    

    public List<Personnel> getAll() {
        return repository.findAll();
    }

    public Personnel getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personnel non trouvé"));
    }

    public Personnel getByLogin(String login) {
        return repository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Personnel introuvable par login"));
    }

    public Personnel getByNumTel(String numTel) {
        return repository.findByNumTel(numTel)
                .orElseThrow(() -> new RuntimeException("Personnel introuvable par numéro"));
    }

        public Personnel getByNmu(String nmu) {
        return repository.findByNmu(nmu)
                .orElseThrow(() -> new RuntimeException("Personnel introuvable avec ce NMU"));
    }

    public List<Personnel> getByTypePersonnel(TypePersonnel type) {
        return repository.findByTypePersonnel(type);
    }

    public Personnel update(Long id, Personnel updated) {
        Personnel personnel = getById(id);
        personnel.setNom(updated.getNom());
        personnel.setPrenom(updated.getPrenom());
        personnel.setLogin(updated.getLogin());
        personnel.setMotDePasse(updated.getMotDePasse());
        personnel.setNumTel(updated.getNumTel());
        personnel.setRole(updated.getRole());
        personnel.setTypePersonnel(updated.getTypePersonnel());
        return repository.save(personnel);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
