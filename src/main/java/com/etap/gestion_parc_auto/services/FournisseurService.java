package com.etap.gestion_parc_auto.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.etap.gestion_parc_auto.models.Fournisseur;
import com.etap.gestion_parc_auto.models.enums.TypeFournisseur;
import com.etap.gestion_parc_auto.repositories.FournisseurRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FournisseurService {

    private final FournisseurRepository fournisseurRepository;

    public Fournisseur ajouterFournisseur(Fournisseur fournisseur) {
        return fournisseurRepository.save(fournisseur);
    }

    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurRepository.findAll();
    }

    public Fournisseur getFournisseurById(Long id) {
        return fournisseurRepository.findById(id).orElse(null);
    }

    public void supprimerFournisseur(Long id) {
        fournisseurRepository.deleteById(id);
    }

    public Fournisseur modifierFournisseur(Long id, Fournisseur updated) {
        Fournisseur existant = getFournisseurById(id);
        if (existant == null) return null;

        existant.setNom(updated.getNom());
        existant.setPrenom(updated.getPrenom());
        existant.setAdresse(updated.getAdresse());
        existant.setTelephone(updated.getTelephone());
        existant.setEmail(updated.getEmail());
        existant.setType(updated.getType());

        return fournisseurRepository.save(existant);
    }

    public List<Fournisseur> getFournisseursParType(TypeFournisseur type) {
        return fournisseurRepository.findByType(type);
    }

    public List<Fournisseur> rechercher(String nom, String prenom, String email, String telephone, TypeFournisseur type) {
        return fournisseurRepository.findAll().stream()
            .filter(f -> nom == null || f.getNom().toLowerCase().contains(nom.toLowerCase()))
            .filter(f -> prenom == null || f.getPrenom().toLowerCase().contains(prenom.toLowerCase()))
            .filter(f -> email == null || f.getEmail().toLowerCase().contains(email.toLowerCase()))
            .filter(f -> telephone == null || f.getTelephone().contains(telephone))
            .filter(f -> type == null || f.getType() == type)
            .toList();
    }
    
}
