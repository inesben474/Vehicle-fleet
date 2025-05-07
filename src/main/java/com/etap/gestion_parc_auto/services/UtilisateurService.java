package com.etap.gestion_parc_auto.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
    
        // 🧠 Conversion selon rôle
        switch (role) {
            case "CHAUFFEUR" -> utilisateur = objectMapper.convertValue(payload, Chauffeur.class);
            case "RESPONSABLE" -> utilisateur = objectMapper.convertValue(payload, Responsable.class);
            case "PERSONNEL" -> utilisateur = objectMapper.convertValue(payload, Personnel.class);
            case "ADMINISTRATEUR" -> utilisateur = objectMapper.convertValue(payload, Administrateur.class);
            default -> throw new RuntimeException("Rôle non reconnu : " + role);
        }
    
        // 🔐 Vérifications d'unicité
        repository.findByLogin(utilisateur.getLogin()).ifPresent(u -> {
            throw new RuntimeException("🔐 Ce login est déjà utilisé.");
        });
    
        repository.findByNumTel(utilisateur.getNumTel()).ifPresent(u -> {
            throw new RuntimeException("📞 Ce numéro est déjà utilisé.");
        });
    
        // ✅ Gérer le mot de passe : obligatoire seulement si fourni
        if (payload.containsKey("motDePasse") && payload.get("motDePasse") != null && !payload.get("motDePasse").toString().isBlank()) {
            utilisateur.setMotDePasse(passwordEncoder.encode(payload.get("motDePasse").toString()));
            utilisateur.setInscriptionComplete(true);
        } else {
            utilisateur.setMotDePasse(null); // important sinon rawPassword will be null!
            utilisateur.setInscriptionComplete(false); // l'utilisateur fera le signup plus tard
        }
    
        return repository.save(utilisateur);
    }
    

    public Utilisateur updateUtilisateur(Long id, Map<String, Object> payload) {
        Utilisateur existing = getById(id);
    
        String nouveauRole = payload.get("role").toString().toUpperCase();
        String ancienRole = existing.getRole().name();
    
        boolean changerType = !ancienRole.equals(nouveauRole);
    
        if (changerType) {
            // 💥 Supprimer l'ancien utilisateur
            repository.delete(existing);
    
            // 💥 Créer un nouvel utilisateur avec les mêmes données + nouveau rôle
            return createUtilisateurFromRole(payload);
        } else {
            // 🔥 Si le type ne change pas, juste mettre à jour les données
            existing.setNom(payload.get("nom").toString());
            existing.setPrenom(payload.get("prenom").toString());
            existing.setLogin(payload.get("login").toString());
            existing.setNumTel(payload.get("numTel").toString());
    
            if (payload.containsKey("motDePasse")) {
                String motDePasse = payload.get("motDePasse").toString();
                if (motDePasse != null && !motDePasse.isBlank()) {
                    existing.setMotDePasse(passwordEncoder.encode(motDePasse));
                }
            }
    
            // Role reste inchangé si pas besoin
            if (existing instanceof Chauffeur chauffeur) {
                if (payload.containsKey("nmu")) chauffeur.setNmu(payload.get("nmu").toString());
                if (payload.containsKey("numeroPermis")) chauffeur.setNumeroPermis(payload.get("numeroPermis").toString());
                if (payload.containsKey("dateExpirationPermis")) chauffeur.setDateExpirationPermis(LocalDate.parse(payload.get("dateExpirationPermis").toString()));
            } else if (existing instanceof Personnel personnel) {
                if (payload.containsKey("typePersonnel")) personnel.setTypePersonnel(TypePersonnel.valueOf(payload.get("typePersonnel").toString().toUpperCase()));
            }
    
            return repository.save(existing);
        }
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

    public void envoyerLienResetMotDePasse(String login) {
        Optional<Utilisateur> opt = repository.findByLogin(login);
        if (opt.isEmpty()) return;
    
        // Ici, tu peux envoyer un email avec un vrai lien (optionnel)
        System.out.println("👉 Simuler l'envoi de lien pour : " + login);
    }
    
    public void reinitialiserMotDePasse(String login, String nouveauMotDePasse) {
        Utilisateur utilisateur = repository.findByLogin(login)
            .orElseThrow(() -> new RuntimeException("❌ Utilisateur non trouvé"));
    
        utilisateur.setMotDePasse(passwordEncoder.encode(nouveauMotDePasse));
        repository.save(utilisateur);
    }
    
}
