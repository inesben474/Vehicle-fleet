package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Administrateur;
import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.Personnel;
import com.etap.gestion_parc_auto.models.Responsable;
import com.etap.gestion_parc_auto.models.Utilisateur;
import com.etap.gestion_parc_auto.models.enums.Role;
import com.etap.gestion_parc_auto.models.enums.TypePersonnel;
import com.etap.gestion_parc_auto.repositories.UtilisateurRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper objectMapper;

    public Utilisateur createUtilisateurFromRole(Map<String, Object> payload) {
        String role = payload.get("role").toString().toUpperCase();
        Utilisateur utilisateur;

        if (role.equals("ADMINISTRATEUR") && repository.findByRole(Role.ADMINISTRATEUR).size() > 0) {
            throw new RuntimeException("❌ Un administrateur existe déjà dans le système.");
        }

        switch (role) {
            case "CHAUFFEUR" -> utilisateur = objectMapper.convertValue(payload, Chauffeur.class);
            case "RESPONSABLE" -> utilisateur = objectMapper.convertValue(payload, Responsable.class);
            case "PERSONNEL" -> utilisateur = objectMapper.convertValue(payload, Personnel.class);
            case "ADMINISTRATEUR" -> utilisateur = objectMapper.convertValue(payload, Administrateur.class);
            default -> throw new RuntimeException("Rôle non reconnu : " + role);
        }

        repository.findByLogin(utilisateur.getLogin()).ifPresent(u -> {
            throw new RuntimeException("🔐 Ce login est déjà utilisé.");
        });

        repository.findByNumTel(utilisateur.getNumTel()).ifPresent(u -> {
            throw new RuntimeException("📞 Ce numéro est déjà utilisé.");
        });

        if (payload.containsKey("motDePasse") && payload.get("motDePasse") != null) {
            utilisateur.setMotDePasse(passwordEncoder.encode(payload.get("motDePasse").toString()));
            utilisateur.setInscriptionComplete(true);
        } else {
            utilisateur.setInscriptionComplete(false); // utilisateur devra faire son inscription après
        }
        
        

        return repository.save(utilisateur);
    }

    public Utilisateur updateUtilisateur(Long id, Map<String, Object> payload) {
        Utilisateur existing = getById(id);

        existing.setNom(payload.get("nom").toString());
        existing.setPrenom(payload.get("prenom").toString());
        existing.setLogin(payload.get("login").toString());
        existing.setMotDePasse(passwordEncoder.encode(payload.get("motDePasse").toString()));
        existing.setNumTel(payload.get("numTel").toString());
        existing.setRole(Role.valueOf(payload.get("role").toString().toUpperCase()));

        switch (existing.getRole()) {
            case CHAUFFEUR -> {
                Chauffeur chauffeur = (Chauffeur) existing;
                chauffeur.setNmu(payload.get("nmu").toString());
                chauffeur.setNumeroPermis(payload.get("numeroPermis").toString());
                chauffeur.setDateExpirationPermis(LocalDate.parse(payload.get("dateExpirationPermis").toString()));
            }
            case PERSONNEL -> {
                Personnel personnel = (Personnel) existing;
                personnel.setTypePersonnel(TypePersonnel.valueOf(payload.get("typePersonnel").toString().toUpperCase()));
            }
        }

        return repository.save(existing);
    }

    public Utilisateur getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    public Utilisateur getByLogin(String login) {
        return repository.findByLogin(login).orElseThrow(() -> new RuntimeException("Utilisateur introuvable par login"));
    }

    public Utilisateur getByNumTel(String numTel) {
        return repository.findByNumTel(numTel).orElseThrow(() -> new RuntimeException("Utilisateur introuvable par numéro"));
    }

    public List<Utilisateur> getByRole(Role role) {
        return repository.findByRole(role);
    }

    public List<Utilisateur> getByNom(String nom) {
        return repository.findByNom(nom);
    }

    public List<Utilisateur> getByPrenom(String prenom) {
        return repository.findByPrenom(prenom);
    }

    public List<Utilisateur> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
